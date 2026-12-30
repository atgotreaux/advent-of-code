package com.gotreaux.aoc.utils.text;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class StringUtilsTest {

    @ParameterizedTest
    @MethodSource("provideRotate")
    void rotate(String value, int distance, String expected) {
        assertEquals(expected, StringUtils.rotate(value, distance));
    }

    private static Stream<Arguments> provideRotate() {
        return Stream.of(
                Arguments.of("abcd", 1, "dabc"),
                Arguments.of("abcd", -1, "bcda"),
                Arguments.of("abcd", 0, "abcd"),
                Arguments.of("abcd", 4, "abcd"),
                Arguments.of("abcd", 6, "cdab"),
                Arguments.of("abcd", -5, "bcda"),
                Arguments.of("", 3, ""));
    }
}
