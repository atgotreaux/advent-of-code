package com.gotreaux.aoc.puzzles.year2026.day2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FulminatingFarmlandPuzzleTest {

    @ParameterizedTest
    @MethodSource("provideTravelDistance")
    void travelDistance(String program, int expected) {
        InputReader inputReader = new StringInputReader(program);

        var puzzle = new FulminatingFarmlandPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideRearrangedTravelDistance")
    void rearrangedTravelDistance(String program, int expected) {
        InputReader inputReader = new StringInputReader(program);

        var puzzle = new FulminatingFarmlandPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partTwo());
    }

    private static Stream<Arguments> provideTravelDistance() {
        return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35));
    }

    private static Stream<Arguments> provideRearrangedTravelDistance() {
        return Stream.of(
                Arguments.of("rybryb", 32),
                Arguments.of("vrvbvg", 33),
                Arguments.of("groovyyoyo", 55),
                Arguments.of("roygbvroygbvroygbv", 103));
    }
}
