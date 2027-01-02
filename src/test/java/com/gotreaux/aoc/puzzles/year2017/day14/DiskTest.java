package com.gotreaux.aoc.puzzles.year2017.day14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.matrix.Cell;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DiskTest {

    @Test
    void usedSquares() {
        var disk = Disk.of("flqrgnkx");

        var usedColumns =
                IntStream.range(0, 8)
                        .filter(col -> disk.usedSquares().contains(new Cell(0, col)))
                        .boxed()
                        .toList();

        assertEquals(List.of(0, 1, 3, 5), usedColumns);
    }

    @ParameterizedTest
    @MethodSource("provideCountRegions")
    void countRegions(Set<Cell> usedSquares, int expected) {
        var disk = new Disk(usedSquares);

        assertEquals(expected, disk.countRegions());
    }

    private static Stream<Arguments> provideCountRegions() {
        return Stream.of(
                Arguments.of(Set.of(), 0),
                Arguments.of(Set.of(new Cell(0, 0)), 1),
                Arguments.of(Set.of(new Cell(0, 0), new Cell(1, 1)), 2),
                Arguments.of(
                        Set.of(
                                new Cell(0, 0),
                                new Cell(1, 0),
                                new Cell(1, 1),
                                new Cell(1, 2),
                                new Cell(0, 2)),
                        1),
                Arguments.of(Set.of(new Cell(0, 127), new Cell(1, 0)), 2));
    }
}
