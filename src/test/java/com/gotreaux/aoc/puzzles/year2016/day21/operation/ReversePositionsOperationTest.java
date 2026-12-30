package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ReversePositionsOperationTest {

    @Test
    void of() {
        Operation expected = new ReversePositionsOperation(0, 4);

        assertEquals(expected, ReversePositionsOperation.of("reverse positions 0 through 4"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReversePositionsOperation.of("reverse positions 0"));
    }

    @ParameterizedTest
    @MethodSource("provideOperations")
    void apply(Operation operation, String password, String expected) {
        assertEquals(expected, operation.apply(password));
    }

    @ParameterizedTest
    @MethodSource("provideOperations")
    void undo(Operation operation, String expected, String password) {
        assertEquals(expected, operation.undo(password));
    }

    private static Stream<Arguments> provideOperations() {
        return Stream.of(
                Arguments.of(new ReversePositionsOperation(0, 4), "edcba", "abcde"),
                Arguments.of(new ReversePositionsOperation(1, 3), "abcde", "adcbe"));
    }
}
