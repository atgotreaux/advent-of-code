package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BackspaceButtonTest {

    @ParameterizedTest
    @MethodSource("providePress")
    void press(int input, int expected) {
        Button button = new BackspaceButton();

        assertEquals(expected, button.press(input));
    }

    private static Stream<Arguments> providePress() {
        return Stream.of(Arguments.of(2, 0), Arguments.of(26, 2), Arguments.of(0, 0));
    }
}
