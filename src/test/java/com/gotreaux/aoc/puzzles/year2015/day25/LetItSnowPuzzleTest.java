package com.gotreaux.aoc.puzzles.year2015.day25;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class LetItSnowPuzzleTest {

    @Test
    void weatherMachineCode() {
        InputReader inputReader = new ResourceInputReader<>(LetItSnowPuzzle.class);

        var puzzle = new LetItSnowPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(27995004L, output.partOne());
    }
}
