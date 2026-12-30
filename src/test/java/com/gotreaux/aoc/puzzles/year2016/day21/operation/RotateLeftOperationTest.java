package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RotateLeftOperationTest {

    @Test
    void of() {
        Operation expected = new RotateLeftOperation(1);

        assertEquals(expected, RotateLeftOperation.of("rotate left 1 step"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(IllegalArgumentException.class, () -> RotateLeftOperation.of("rotate left 1"));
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
                Arguments.of(new RotateLeftOperation(1), "abcde", "bcdea"),
                Arguments.of(new RotateLeftOperation(2), "abcde", "cdeab"));
    }
}
