package com.gotreaux.aoc.puzzles.year2026.day2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WaypointTest {

    @ParameterizedTest
    @MethodSource("provideDistanceTo")
    void distanceTo(Waypoint start, Waypoint end, int expectedDistance) {
        assertEquals(expectedDistance, start.distanceTo(end));
    }

    private static Stream<Arguments> provideDistanceTo() {
        return Stream.of(
                Arguments.of(Waypoint.RED, Waypoint.ORANGE, 1),
                Arguments.of(Waypoint.ORANGE, Waypoint.BLUE, 3),
                Arguments.of(Waypoint.BLUE, Waypoint.BLUE, 6),
                Arguments.of(Waypoint.BLUE, Waypoint.VIOLET, 1),
                Arguments.of(Waypoint.VIOLET, Waypoint.BLUE, 5));
    }
}
