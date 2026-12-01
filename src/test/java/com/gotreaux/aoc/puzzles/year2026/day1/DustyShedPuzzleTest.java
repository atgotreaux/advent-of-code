package com.gotreaux.aoc.puzzles.year2026.day1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class DustyShedPuzzleTest {

    @Test
    void productOfMostFrequentIds() {
        InputReader inputReader = new ResourceInputReader<>(DustyShedPuzzle.class);

        var puzzle = new DustyShedPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(186276, output.partOne());
    }

    @Test
    void productOfLeastFrequentIds() {
        InputReader inputReader = new ResourceInputReader<>(DustyShedPuzzle.class);

        var puzzle = new DustyShedPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(193050, output.partTwo());
    }
}
