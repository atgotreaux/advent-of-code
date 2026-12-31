package com.gotreaux.aoc.puzzles.year2016.day24;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DuctMapTest {

    @ParameterizedTest
    @MethodSource("provideFewestSteps")
    void fewestSteps(List<String> lines, int expected) {
        var ductMap = DuctMap.of(lines);

        assertEquals(expected, ductMap.fewestSteps());
    }

    @ParameterizedTest
    @MethodSource("provideFewestStepsWithReturn")
    void fewestStepsWithReturn(List<String> lines, int expected) {
        var ductMap = DuctMap.of(lines);

        assertEquals(expected, ductMap.fewestStepsWithReturn());
    }

    private static Stream<Arguments> provideFewestSteps() {
        return Stream.of(
                Arguments.of(List.of("0#1", "..."), 4),
                Arguments.of(List.of("3..0.1.......2"), 16),
                Arguments.of(List.of("1.0...2"), 8),
                Arguments.of(List.of("2.1.0....3"), 13));
    }

    private static Stream<Arguments> provideFewestStepsWithReturn() {
        return Stream.of(
                Arguments.of(List.of("0#1", "..."), 8),
                Arguments.of(List.of("1.0...2"), 12),
                Arguments.of(List.of("2.0.1.3"), 12));
    }
}
