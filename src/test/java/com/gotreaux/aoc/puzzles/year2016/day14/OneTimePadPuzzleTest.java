package com.gotreaux.aoc.puzzles.year2016.day14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import org.junit.jupiter.api.Test;

class OneTimePadPuzzleTest {

    @Test
    void indexOf64thKey() {
        InputReader inputReader = new StringInputReader("abc");

        var puzzle = new OneTimePadPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(22728, output.partOne());
    }

    @Test
    void indexOf64thStretchedKey() {
        InputReader inputReader = new StringInputReader("abc");

        var puzzle = new OneTimePadPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(22551, output.partTwo());
    }
}
