package com.gotreaux.aoc.puzzles.year2016.day17;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TwoStepsForwardPuzzleTest {

    @ParameterizedTest
    @MethodSource("provideShortestPath")
    void shortestPath(String input, String expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new TwoStepsForwardPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideLongestPathLength")
    void longestPathLength(String input, int expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new TwoStepsForwardPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partTwo());
    }

    private static Stream<Arguments> provideShortestPath() {
        return Stream.of(
                Arguments.of("ihgpwlah", "DDRRRD"),
                Arguments.of("kglvqrro", "DDUDRLRRUDRD"),
                Arguments.of("ulqzkmiv", "DRURDRUDDLLDLUURRDULRLDUUDDDRR"));
    }

    private static Stream<Arguments> provideLongestPathLength() {
        return Stream.of(
                Arguments.of("ihgpwlah", 370),
                Arguments.of("kglvqrro", 492),
                Arguments.of("ulqzkmiv", 830));
    }
}
