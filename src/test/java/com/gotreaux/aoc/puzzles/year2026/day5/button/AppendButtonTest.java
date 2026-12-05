package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AppendButtonTest {

    @Test
    void throwsIfNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new AppendButton(-1));
    }

    @ParameterizedTest
    @MethodSource("providePress")
    void press(int value, int input, int expected) {
        Button button = new AppendButton(value);

        assertEquals(expected, button.press(input));
    }

    private static Stream<Arguments> providePress() {
        return Stream.of(
                Arguments.of(3, 0, 3),
                Arguments.of(3, 3, 33),
                Arguments.of(12, 0, 12),
                Arguments.of(12, 3, 312),
                Arguments.of(0, 0, 0),
                Arguments.of(0, 3, 30));
    }
}
