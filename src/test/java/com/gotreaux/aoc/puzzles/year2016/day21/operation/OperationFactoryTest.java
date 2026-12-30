package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class OperationFactoryTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Class<? extends Operation> expectedClass) {
        var operation = OperationFactory.of(line);

        assertInstanceOf(expectedClass, operation);
    }

    @Test
    void throwsIfUnknownOperation() {
        assertThrows(IllegalArgumentException.class, () -> OperationFactory.of("shuffle letters"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("swap position 4 with position 0", SwapPositionOperation.class),
                Arguments.of("swap letter d with letter b", SwapLetterOperation.class),
                Arguments.of("rotate left 1 step", RotateLeftOperation.class),
                Arguments.of("rotate right 2 steps", RotateRightOperation.class),
                Arguments.of("rotate based on position of letter b", RotateLetterOperation.class),
                Arguments.of("reverse positions 0 through 4", ReversePositionsOperation.class),
                Arguments.of("move position 1 to position 4", MovePositionOperation.class));
    }
}
