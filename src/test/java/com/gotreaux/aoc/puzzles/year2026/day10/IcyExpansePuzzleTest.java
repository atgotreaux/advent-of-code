package com.gotreaux.aoc.puzzles.year2026.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class IcyExpansePuzzleTest {

    @Test
    void productOfFewestIndividualInstructions() {
        InputReader inputReader = new ResourceInputReader<>(IcyExpansePuzzle.class);

        var puzzle = new IcyExpansePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(48384L, output.partOne());
    }

    @Test
    void productOfBroadcastInstructionSums() {
        InputReader inputReader = new ResourceInputReader<>(IcyExpansePuzzle.class);

        var puzzle = new IcyExpansePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(11424L, output.partTwo());
    }
}
