package com.gotreaux.aoc.puzzles.year2026.day7;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class LavaFlowsPuzzleTest {

    @Test
    void coordinatesOfShovel() {
        InputReader inputReader = new ResourceInputReader<>(LavaFlowsPuzzle.class);

        var puzzle = new LavaFlowsPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals("10185,13797", output.partOne());
    }
}
