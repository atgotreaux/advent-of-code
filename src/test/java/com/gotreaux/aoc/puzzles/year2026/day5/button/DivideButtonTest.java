package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class DivideButtonTest {

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void throwsIfNonPositiveValue(int value) {
        assertThrows(IllegalArgumentException.class, () -> new DivideButton(value));
    }

    @ParameterizedTest
    @MethodSource("providePress")
    void press(int value, int input, int expected) {
        Button button = new DivideButton(value);

        assertEquals(expected, button.press(input));
    }

    private static Stream<Arguments> providePress() {
        return Stream.of(Arguments.of(7, 118, 16), Arguments.of(7, 16, 2));
    }
}
