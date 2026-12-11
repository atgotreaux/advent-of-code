package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PeacefulParlorPuzzleTest {

    @ParameterizedTest
    @MethodSource("providePartiallyRepairedPrintTime")
    void partiallyRepairedPrintTime(String inputFile, long expectedPrintTime) {
        InputReader inputReader = new ResourceInputReader<>(PeacefulParlorPuzzle.class, inputFile);

        var puzzle = new PeacefulParlorPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expectedPrintTime, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideFullyRepairedPrintTime")
    void fullyRepairedPrintTime(String inputFile, long expectedPrintTime) {
        InputReader inputReader = new ResourceInputReader<>(PeacefulParlorPuzzle.class, inputFile);

        var puzzle = new PeacefulParlorPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expectedPrintTime, output.partTwo());
    }

    private static Stream<Arguments> providePartiallyRepairedPrintTime() {
        return Stream.of(
                Arguments.of("ExampleOne.txt", 290521L),
                Arguments.of("ExampleTwo.txt", 50104L),
                Arguments.of("ExampleThree.txt", 1853455L));
    }

    private static Stream<Arguments> provideFullyRepairedPrintTime() {
        return Stream.of(
                Arguments.of("ExampleOne.txt", 662985L),
                Arguments.of("ExampleTwo.txt", 50104L),
                Arguments.of("ExampleThree.txt", 2663193L));
    }
}
