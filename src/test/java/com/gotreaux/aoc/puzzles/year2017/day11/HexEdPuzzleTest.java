package com.gotreaux.aoc.puzzles.year2017.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HexEdPuzzleTest {

    @ParameterizedTest
    @MethodSource("provideFewestSteps")
    void fewestSteps(String input, int expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new HexEdPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideFurthestSteps")
    void furthestSteps(String input, int expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new HexEdPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partTwo());
    }

    private static Stream<Arguments> provideFewestSteps() {
        return Stream.of(
                Arguments.of("ne,ne,ne", 3),
                Arguments.of("ne,ne,sw,sw", 0),
                Arguments.of("ne,ne,s,s", 2),
                Arguments.of("se,sw,se,sw,sw", 3));
    }

    private static Stream<Arguments> provideFurthestSteps() {
        return Stream.of(
                Arguments.of("ne,ne,ne", 3),
                Arguments.of("ne,ne,sw,sw", 2),
                Arguments.of("ne,ne,s,s", 2),
                Arguments.of("se,sw,se,sw,sw", 3),
                Arguments.of("n,n,n,s,s", 3));
    }
}
