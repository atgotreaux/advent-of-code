package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MultiplyButtonTest {

    @Test
    void throwsIfNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new MultiplyButton(-1));
    }

    @ParameterizedTest
    @MethodSource("providePress")
    void press(int value, int input, int expected) {
        Button button = new MultiplyButton(value);

        assertEquals(expected, button.press(input));
    }

    private static Stream<Arguments> providePress() {
        return Stream.of(Arguments.of(11, 0, 0), Arguments.of(11, 123, 1353));
    }
}
