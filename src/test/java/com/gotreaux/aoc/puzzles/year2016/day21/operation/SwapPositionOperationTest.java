package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SwapPositionOperationTest {

    @Test
    void of() {
        Operation expected = new SwapPositionOperation(4, 0);

        assertEquals(expected, SwapPositionOperation.of("swap position 4 with position 0"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(
                IllegalArgumentException.class, () -> SwapPositionOperation.of("swap position 4"));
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
        return Stream.of(Arguments.of(new SwapPositionOperation(4, 0), "abcde", "ebcda"));
    }
}
