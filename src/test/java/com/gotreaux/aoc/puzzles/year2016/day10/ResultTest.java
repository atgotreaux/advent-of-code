package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ResultTest {

    private static final Result EXAMPLE =
            new Result(
                    List.of(
                            new Comparison(2, 2, 5),
                            new Comparison(1, 2, 3),
                            new Comparison(0, 3, 5)),
                    Map.of(0, 5, 1, 2, 2, 3));

    @Test
    void throwsIfNoMatchingComparison() {
        assertThrows(NoSuchElementException.class, () -> EXAMPLE.getComparisonId(2, 4));
    }

    @Test
    void throwsIfNoMatchingOutput() {
        assertThrows(NoSuchElementException.class, () -> EXAMPLE.getOutput(3));
    }

    @ParameterizedTest
    @MethodSource("provideGetComparisonId")
    void getComparisonId(int first, int second, int expected) {
        assertEquals(expected, EXAMPLE.getComparisonId(first, second));
    }

    @ParameterizedTest
    @MethodSource("provideGetOutput")
    void getOutput(int id, int expected) {
        assertEquals(expected, EXAMPLE.getOutput(id));
    }

    private static Stream<Arguments> provideGetComparisonId() {
        return Stream.of(Arguments.of(5, 2, 2), Arguments.of(2, 3, 1), Arguments.of(3, 5, 0));
    }

    private static Stream<Arguments> provideGetOutput() {
        return Stream.of(Arguments.of(0, 5), Arguments.of(1, 2), Arguments.of(2, 3));
    }
}
