package com.gotreaux.aoc.puzzles.year2016.day24;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class AirDuctSpelunkingPuzzleTest {

    @Test
    void fewestSteps() {
        InputReader inputReader = new ResourceInputReader<>(AirDuctSpelunkingPuzzle.class);

        var puzzle = new AirDuctSpelunkingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(14, output.partOne());
    }
}
