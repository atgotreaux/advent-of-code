package com.gotreaux.aoc.puzzles.year2026.day10;

import com.gotreaux.aoc.utils.graph.AStar;
import com.gotreaux.aoc.utils.graph.BFS;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.CellValue;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.LabeledEnumMatrixProvider;
import java.util.Collection;
import java.util.List;
import java.util.Map;

record Region(Matrix<Tile> map) {

    static Region of(List<String> lines) {
        return new Region(new Matrix<>(lines, new LabeledEnumMatrixProvider<>(Tile.class)));
    }

    long fewestIndividualInstructions() {
        var distances = distancesToShelter();

        return broadcast().sum(distances::get);
    }

    long fewestBroadcastInstructions() {
        var distances = distancesToShelter();

        return AStar.ofUnweighted(this::broadcasts, broadcast -> broadcast.max(distances::get))
                .getDistance(broadcast(), broadcast -> broadcast.all(this::isShelter));
    }

    private Broadcast broadcast() {
        return new Broadcast(cellsOf(Tile.ROBOT));
    }

    private Map<Cell, Integer> distancesToShelter() {
        return new BFS<>(this::openNeighbors).getDistances(cellsOf(Tile.SHELTER));
    }

    private List<Broadcast> broadcasts(Broadcast broadcast) {
        return Direction.cardinal().stream()
                .map(direction -> broadcast.move(robot -> step(robot, direction)))
                .toList();
    }

    private Cell step(Cell robot, Direction direction) {
        var next = robot.move(direction);

        return isOpen(next) ? next : robot;
    }

    private Collection<Cell> openNeighbors(Cell cell) {
        return Direction.cardinal().stream().map(cell::move).filter(this::isOpen).toList();
    }

    boolean isOpen(Cell cell) {
        return map.isWithinBounds(cell) && map.get(cell).isOpen();
    }

    private boolean isShelter(Cell cell) {
        return map.get(cell) == Tile.SHELTER;
    }

    private Collection<Cell> cellsOf(Tile tile) {
        return map.stream().filter(cv -> cv.value() == tile).map(CellValue::cell).toList();
    }
}
