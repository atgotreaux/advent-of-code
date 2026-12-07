package com.gotreaux.aoc.puzzles.year2026.day6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LightTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Light expected) {
        var actual = Light.of(line);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"7", "7-", "-8", "7-8-9"})
    void throwsIfInvalidFormat(String line) {
        assertThrows(IllegalArgumentException.class, () -> Light.of(line));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("7-8", new Light(7, List.of(8))),
                Arguments.of("6-9,8", new Light(6, List.of(9, 8))),
                Arguments.of("1-4,6", new Light(1, List.of(4, 6))),
                Arguments.of("5-7,6,2", new Light(5, List.of(7, 6, 2))),
                Arguments.of("9-2,4", new Light(9, List.of(2, 4))),
                Arguments.of("3-1", new Light(3, List.of(1))),
                Arguments.of("8-3", new Light(8, List.of(3))));
    }
}
