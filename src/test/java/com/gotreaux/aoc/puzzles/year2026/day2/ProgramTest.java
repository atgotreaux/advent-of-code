package com.gotreaux.aoc.puzzles.year2026.day2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ProgramTest {

    @Test
    void of() {
        var program = Program.of("roygbv");

        assertEquals(
                List.of(
                        Waypoint.RED,
                        Waypoint.ORANGE,
                        Waypoint.YELLOW,
                        Waypoint.GREEN,
                        Waypoint.BLUE,
                        Waypoint.VIOLET),
                program.instructions());
    }

    @ParameterizedTest
    @MethodSource("provideTravelDistance")
    void travelDistance(CharSequence input, int expectedDistance) {
        var program = Program.of(input);

        assertEquals(expectedDistance, program.travelDistance());
    }

    @ParameterizedTest
    @MethodSource("provideRearrange")
    void rearrange(CharSequence input, CharSequence expectedInput) {
        var program = Program.of(input);

        assertEquals(Program.of(expectedInput), program.rearrange());
    }

    private static Stream<Arguments> provideTravelDistance() {
        return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35));
    }

    private static Stream<Arguments> provideRearrange() {
        return Stream.of(Arguments.of("rybryb", "rrbbyy"), Arguments.of("vrvbvg", "rvvvbg"));
    }
}
