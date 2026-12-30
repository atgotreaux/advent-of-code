package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SwapLetterOperationTest {

    @Test
    void of() {
        Operation expected = new SwapLetterOperation("d", "b");

        assertEquals(expected, SwapLetterOperation.of("swap letter d with letter b"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(IllegalArgumentException.class, () -> SwapLetterOperation.of("swap letter d"));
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
        return Stream.of(Arguments.of(new SwapLetterOperation("d", "b"), "ebcda", "edcba"));
    }
}
