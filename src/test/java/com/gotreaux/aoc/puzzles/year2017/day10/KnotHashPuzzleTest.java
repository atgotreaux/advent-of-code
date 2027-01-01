package com.gotreaux.aoc.puzzles.year2017.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class KnotHashPuzzleTest {

    @ParameterizedTest
    @MethodSource("provideDenseHexHash")
    void denseHexHash(String input, String expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new KnotHashPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partTwo());
    }

    private static Stream<Arguments> provideDenseHexHash() {
        return Stream.of(
                Arguments.of("1,2,3", "3efbe78a8d82f29979031a4aa0b16a9d"),
                Arguments.of("1,2,4", "63960835bcdc130f0b66d7ff4f6a5a8e"));
    }
}
