package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MovePositionOperationTest {

    @Test
    void of() {
        Operation expected = new MovePositionOperation(1, 4);

        assertEquals(expected, MovePositionOperation.of("move position 1 to position 4"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(
                IllegalArgumentException.class, () -> MovePositionOperation.of("move position 1"));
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
                Arguments.of(new MovePositionOperation(1, 4), "bcdea", "bdeac"),
                Arguments.of(new MovePositionOperation(3, 0), "bdeac", "abdec"));
    }
}
