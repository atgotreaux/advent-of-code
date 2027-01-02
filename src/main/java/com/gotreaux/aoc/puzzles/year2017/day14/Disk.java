package com.gotreaux.aoc.puzzles.year2017.day14;

import com.gotreaux.aoc.utils.crypto.KnotHash;
import com.gotreaux.aoc.utils.graph.DisjointSet;
import com.gotreaux.aoc.utils.graph.edge.UnweightedEdge;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record Disk(Set<Cell> usedSquares) {

    private static final int SIZE = 128;
    private static final int HEX_RADIX = 16;
    private static final List<Direction> FORWARD_DIRECTIONS =
            List.of(Direction.EAST, Direction.SOUTH);

    static Disk of(String key) {
        var usedSquares =
                IntStream.range(0, SIZE)
                        .mapToObj(row -> usedSquaresInRow(key, row))
                        .flatMap(Collection::stream)
                        .collect(Collectors.toUnmodifiableSet());

        return new Disk(usedSquares);
    }

    int countUsedSquares() {
        return usedSquares.size();
    }

    int countRegions() {
        var regions = new DisjointSet<>(usedSquares);
        usedSquares.stream()
                .map(this::usedNeighbors)
                .flatMap(Collection::stream)
                .forEach(regions::union);

        return regions.getRankCount();
    }

    private Collection<UnweightedEdge<Cell>> usedNeighbors(Cell square) {
        return FORWARD_DIRECTIONS.stream()
                .map(square::move)
                .filter(usedSquares::contains)
                .map(neighbor -> new UnweightedEdge<>(square, neighbor))
                .toList();
    }

    private static Collection<Cell> usedSquaresInRow(String key, int row) {
        var bits = new BigInteger(KnotHash.hash("%s-%d".formatted(key, row)), HEX_RADIX);

        return IntStream.range(0, SIZE)
                .filter(col -> bits.testBit(SIZE - 1 - col))
                .mapToObj(col -> new Cell(row, col))
                .toList();
    }
}
