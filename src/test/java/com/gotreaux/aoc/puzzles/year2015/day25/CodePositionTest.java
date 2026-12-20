package com.gotreaux.aoc.puzzles.year2015.day25;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CodePositionTest {

    @Test
    void of() {
        assertEquals(
                new CodePosition(6L, 6L), CodePosition.of("Enter the code at row 6, column 6."));
    }

    @Test
    void throwsIfNoPosition() {
        assertThrows(IllegalArgumentException.class, () -> CodePosition.of("Enter the code"));
    }

    @Test
    void throwsIfNonPositiveRow() {
        assertThrows(
                IllegalArgumentException.class,
                () -> CodePosition.of("Enter the code at row -6, column 6."));
    }

    @Test
    void throwsIfNonPositiveCol() {
        assertThrows(
                IllegalArgumentException.class,
                () -> CodePosition.of("Enter the code at row 6, column -6."));
    }

    @ParameterizedTest
    @MethodSource("provideStepsFromStart")
    void stepsFromStart(long row, long column, BigInteger expectedSteps) {
        var position = new CodePosition(row, column);

        assertEquals(expectedSteps, position.stepsFromStart());
    }

    private static Stream<Arguments> provideStepsFromStart() {
        return Stream.of(
                Arguments.of(1L, 1L, BigInteger.ZERO),
                Arguments.of(2L, 1L, BigInteger.ONE),
                Arguments.of(4L, 2L, BigInteger.valueOf(11L)),
                Arguments.of(1L, 5L, BigInteger.valueOf(14L)));
    }
}
