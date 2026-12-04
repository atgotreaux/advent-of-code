package com.gotreaux.aoc.puzzles.year2026.day4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class PerilousPierPuzzleTest {

    @Test
    void sumOfRequiredInstructions() {
        InputReader inputReader =
                new ResourceInputReader<>(PerilousPierPuzzle.class, "ExampleOne.txt");

        var puzzle = new PerilousPierPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(16, output.partOne());
    }

    @Test
    void giantBarcodeInstructionCount() {
        InputReader inputReader =
                new ResourceInputReader<>(PerilousPierPuzzle.class, "ExampleTwo.txt");

        var puzzle = new PerilousPierPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(16, output.partTwo());
    }
}
