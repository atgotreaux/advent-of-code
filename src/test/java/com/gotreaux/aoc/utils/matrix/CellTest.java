package com.gotreaux.aoc.utils.matrix;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collection;
import java.util.HashSet;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CellTest {

    @ParameterizedTest
    @MethodSource("provideMove")
    void move(Cell cell, Direction direction, Cell expected) {
        assertEquals(expected, cell.move(direction));
    }

    @RepeatedTest(5)
    void hashCodeMatchesEquals() {
        var generator = RandomGenerator.getDefault();
        var row = generator.nextInt(-1000, 1000);
        var col = generator.nextInt(-1000, 1000);

        var first = new Cell(row, col);
        var second = new Cell(row, col);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void distinctHashCodesOnDenseGrid() {
        var min = -200;
        var max = 200;
        var side = max - min + 1;
        Collection<Integer> hashes = new HashSet<>(side * side);

        for (var row = min; row <= max; row++) {
            for (var col = min; col <= max; col++) {
                hashes.add(new Cell(row, col).hashCode());
            }
        }

        assertEquals(side * side, hashes.size());
    }

    private static Stream<Arguments> provideMove() {
        return Stream.of(
                Arguments.of(new Cell(5, 5), Direction.NORTH, new Cell(4, 5)),
                Arguments.of(new Cell(5, 5), Direction.SOUTH, new Cell(6, 5)),
                Arguments.of(new Cell(5, 5), Direction.EAST, new Cell(5, 6)),
                Arguments.of(new Cell(5, 5), Direction.WEST, new Cell(5, 4)),
                Arguments.of(new Cell(5, 5), Direction.NORTHEAST, new Cell(4, 6)),
                Arguments.of(new Cell(5, 5), Direction.NORTHWEST, new Cell(4, 4)),
                Arguments.of(new Cell(5, 5), Direction.SOUTHEAST, new Cell(6, 6)),
                Arguments.of(new Cell(5, 5), Direction.SOUTHWEST, new Cell(6, 4)),
                Arguments.of(new Cell(0, 0), Direction.NORTH, new Cell(-1, 0)),
                Arguments.of(new Cell(0, 0), Direction.WEST, new Cell(0, -1)),
                Arguments.of(new Cell(10, 10), Direction.SOUTH, new Cell(11, 10)),
                Arguments.of(new Cell(10, 10), Direction.EAST, new Cell(10, 11)));
    }
}
