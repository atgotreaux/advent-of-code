package com.gotreaux.aoc.puzzles.year2016.day24;

import com.gotreaux.aoc.utils.collection.CollectionUtils;
import com.gotreaux.aoc.utils.graph.BFS;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.CellValue;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record DuctMap(Matrix<Character> ducts) {

    private static final char START = '0';
    private static final char WALL = '#';

    static DuctMap of(List<String> lines) {
        return new DuctMap(new Matrix<>(lines, new CharMatrixProvider()));
    }

    int fewestSteps() {
        return fewestSteps(false);
    }

    int fewestStepsWithReturn() {
        return fewestSteps(true);
    }

    private int fewestSteps(boolean returnToStart) {
        var start = cellsMatching(value -> value == START).getFirst();
        var targets = cellsMatching(value -> Character.isDigit(value) && value != START);

        var bfs = new BFS<>(this::openNeighbors);
        var distances =
                Stream.concat(Stream.of(start), targets.stream())
                        .collect(
                                Collectors.toUnmodifiableMap(
                                        Function.identity(), bfs::getDistances));

        return CollectionUtils.permutations(targets).stream()
                .mapToInt(route -> countSteps(start, route, distances, returnToStart))
                .min()
                .orElseThrow();
    }

    private static int countSteps(
            Cell start,
            Iterable<Cell> route,
            Map<Cell, Map<Cell, Integer>> distances,
            boolean returnToStart) {
        var steps = 0;
        var current = start;

        for (var next : route) {
            steps += distances.get(current).get(next);
            current = next;
        }

        if (returnToStart) {
            steps += distances.get(current).get(start);
        }

        return steps;
    }

    private List<Cell> cellsMatching(Predicate<Character> predicate) {
        return ducts.stream()
                .filter(cv -> predicate.test(cv.value()))
                .map(CellValue::cell)
                .toList();
    }

    private List<Cell> openNeighbors(Cell cell) {
        return Direction.cardinal().stream().map(cell::move).filter(this::isOpen).toList();
    }

    private boolean isOpen(Cell cell) {
        return ducts.isWithinBounds(cell) && ducts.get(cell) != WALL;
    }
}
