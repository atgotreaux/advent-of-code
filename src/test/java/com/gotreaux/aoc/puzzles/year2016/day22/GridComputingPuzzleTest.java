package com.gotreaux.aoc.puzzles.year2016.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class GridComputingPuzzleTest {

    @Test
    void fewestStepsToAccessGoal() {
        InputReader inputReader = new ResourceInputReader<>(GridComputingPuzzle.class);

        var puzzle = new GridComputingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(7L, output.partTwo());
    }
}
