package com.gotreaux.aoc.puzzles.year2016.day16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class DragonCurveTest {

    @ParameterizedTest
    @MethodSource("provideBitAt")
    void bitAt(String initialState, CharSequence expected) {
        var curve = new DragonCurve(initialState);

        var actual =
                IntStream.range(0, expected.length())
                        .mapToObj(i -> curve.bitAt(i) ? "1" : "0")
                        .collect(Collectors.joining());

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "102", "abc"})
    void throwsIfInvalidInitiateState(String initialState) {
        assertThrows(IllegalArgumentException.class, () -> new DragonCurve(initialState));
    }

    private static Stream<Arguments> provideBitAt() {
        return Stream.of(
                Arguments.of("1", "100"),
                Arguments.of("0", "001"),
                Arguments.of("11111", "11111000000"),
                Arguments.of("111100001010", "1111000010100101011110000"),
                Arguments.of("10000", "10000011110"),
                Arguments.of("10000", "10000011110010000111110"),
                Arguments.of("1", "100011001001110"));
    }
}
