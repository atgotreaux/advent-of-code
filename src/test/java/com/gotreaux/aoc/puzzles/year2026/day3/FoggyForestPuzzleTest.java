package com.gotreaux.aoc.puzzles.year2026.day3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FoggyForestPuzzleTest {

    @ParameterizedTest
    @MethodSource("provideGridAlignedSquares")
    void gridAlignedSquares(String inputFile, int expectedSquares) {
        InputReader inputReader = new ResourceInputReader<>(FoggyForestPuzzle.class, inputFile);

        var puzzle = new FoggyForestPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expectedSquares, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideAnyRotationSquares")
    void anyRotationSquares(String inputFile, int expectedSquares) {
        InputReader inputReader = new ResourceInputReader<>(FoggyForestPuzzle.class, inputFile);

        var puzzle = new FoggyForestPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expectedSquares, output.partTwo());
    }

    private static Stream<Arguments> provideGridAlignedSquares() {
        return Stream.of(
                Arguments.of("ExampleOne.txt", 1),
                Arguments.of("ExampleTwo.txt", 1),
                Arguments.of("ExampleThree.txt", 2),
                Arguments.of("ExampleFour.txt", 2),
                Arguments.of("ExampleFive.txt", 5),
                Arguments.of("ExampleSix.txt", 30));
    }

    private static Stream<Arguments> provideAnyRotationSquares() {
        return Stream.of(
                Arguments.of("ExampleOne.txt", 1),
                Arguments.of("ExampleSeven.txt", 1),
                Arguments.of("ExampleEight.txt", 1),
                Arguments.of("ExampleNine.txt", 1),
                Arguments.of("ExampleTen.txt", 6),
                Arguments.of("ExampleEleven.txt", 6),
                Arguments.of("ExampleTwo.txt", 5),
                Arguments.of("ExampleTwelve.txt", 196));
    }
}
