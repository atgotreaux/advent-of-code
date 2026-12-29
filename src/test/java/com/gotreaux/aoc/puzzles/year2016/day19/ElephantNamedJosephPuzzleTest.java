package com.gotreaux.aoc.puzzles.year2016.day19;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import org.junit.jupiter.api.Test;

class ElephantNamedJosephPuzzleTest {

    @Test
    void elfIdWithAllPresentsStealingLeft() {
        InputReader inputReader = new StringInputReader("5");

        var puzzle = new ElephantNamedJosephPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(3L, output.partOne());
    }

    @Test
    void elfIdWithAllPresentsStealingAcross() {
        InputReader inputReader = new StringInputReader("5");

        var puzzle = new ElephantNamedJosephPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(2L, output.partTwo());
    }
}
