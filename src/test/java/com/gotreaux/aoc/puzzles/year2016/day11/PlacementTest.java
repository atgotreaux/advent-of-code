package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PlacementTest {

    @ParameterizedTest
    @MethodSource("provideCompareTo")
    void compareTo(Comparable<Placement> first, Placement second, int expectedSignum) {
        assertEquals(expectedSignum, Integer.signum(first.compareTo(second)));
    }

    private static Stream<Arguments> provideCompareTo() {
        var firstFirst = new Placement(Level.FIRST, Level.FIRST);
        var firstSecond = new Placement(Level.FIRST, Level.SECOND);
        var secondFirst = new Placement(Level.SECOND, Level.FIRST);

        return Stream.of(
                Arguments.of(firstFirst, secondFirst, -1),
                Arguments.of(secondFirst, firstFirst, 1),
                Arguments.of(firstFirst, firstSecond, -1),
                Arguments.of(firstSecond, firstFirst, 1),
                Arguments.of(firstFirst, new Placement(Level.FIRST, Level.FIRST), 0));
    }
}
