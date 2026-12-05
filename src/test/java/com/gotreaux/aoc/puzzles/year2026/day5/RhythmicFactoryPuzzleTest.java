package com.gotreaux.aoc.puzzles.year2026.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class RhythmicFactoryPuzzleTest {

    @Test
    void sumOfPossibleNumbers() {
        InputReader inputReader = new ResourceInputReader<>(RhythmicFactoryPuzzle.class);

        var puzzle = new RhythmicFactoryPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(4268, output.partOne());
    }

    @Test
    void sumOfAllPossibleNumbers() {
        InputReader inputReader = new ResourceInputReader<>(RhythmicFactoryPuzzle.class);

        var puzzle = new RhythmicFactoryPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(35332647, output.partTwo());
    }
}
