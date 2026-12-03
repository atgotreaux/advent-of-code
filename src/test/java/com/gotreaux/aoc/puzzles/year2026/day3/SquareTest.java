package com.gotreaux.aoc.puzzles.year2026.day3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.matrix.Cell;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SquareTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(Cell topLeft, Cell topRight, Square expected) {
        assertEquals(expected, Square.of(topLeft, topRight));
    }

    @ParameterizedTest
    @MethodSource("provideIsGridAligned")
    void isGridAligned(Square square, boolean expected) {
        assertEquals(expected, square.isGridAligned());
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        new Cell(0, 0),
                        new Cell(0, 4),
                        new Square(new Cell(0, 0), new Cell(0, 4), new Cell(4, 4), new Cell(4, 0))),
                Arguments.of(
                        new Cell(0, 1),
                        new Cell(1, 4),
                        new Square(new Cell(0, 1), new Cell(1, 4), new Cell(4, 3), new Cell(3, 0))),
                Arguments.of(
                        new Cell(0, 4),
                        new Cell(4, 6),
                        new Square(
                                new Cell(0, 4), new Cell(4, 6), new Cell(6, 2), new Cell(2, 0))));
    }

    private static Stream<Arguments> provideIsGridAligned() {
        return Stream.of(
                Arguments.of(Square.of(new Cell(0, 0), new Cell(0, 4)), true),
                Arguments.of(Square.of(new Cell(0, 2), new Cell(2, 4)), false));
    }
}
