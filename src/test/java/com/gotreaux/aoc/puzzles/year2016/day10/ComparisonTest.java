package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ComparisonTest {

    @Test
    void throwsIfLowGreaterThanHigh() {
        assertThrows(IllegalArgumentException.class, () -> new Comparison(2, 5, 2));
    }

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(Comparison comparison, int first, int second, boolean expected) {
        assertEquals(expected, comparison.compares(first, second));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(new Comparison(2, 2, 5), 2, 5, true),
                Arguments.of(new Comparison(2, 2, 5), 5, 2, true),
                Arguments.of(new Comparison(2, 2, 5), 5, 3, false));
    }
}
