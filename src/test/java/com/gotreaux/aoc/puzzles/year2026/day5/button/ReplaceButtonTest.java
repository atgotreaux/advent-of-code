package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ReplaceButtonTest {

    @ParameterizedTest
    @MethodSource("provideNegativeValues")
    void throwsIfNegativeValue(int from, int to) {
        assertThrows(IllegalArgumentException.class, () -> new ReplaceButton(from, to));
    }

    @ParameterizedTest
    @MethodSource("providePress")
    void press(int from, int to, int input, int expected) {
        Button button = new ReplaceButton(from, to);

        assertEquals(expected, button.press(input));
    }

    private static Stream<Arguments> provideNegativeValues() {
        return Stream.of(Arguments.of(-1, 8), Arguments.of(1, -8));
    }

    private static Stream<Arguments> providePress() {
        return Stream.of(Arguments.of(1, 8, 101, 808), Arguments.of(0, 8, 0, 8));
    }
}
