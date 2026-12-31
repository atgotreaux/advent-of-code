package com.gotreaux.aoc.puzzles.year2016.day23;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import org.junit.jupiter.api.Test;

class SafeCrackingPuzzleTest {

    @Test
    void valueSentToSafe() {
        InputReader inputReader = new ResourceInputReader<>(SafeCrackingPuzzle.class);

        var puzzle = new SafeCrackingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(3L, output.partOne());
    }

    @Test
    void valueSentToSafeStartsFromEggs() {
        InputReader inputReader = new StringInputReader("inc a");

        var puzzle = new SafeCrackingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(8L, output.partOne());
    }

    @Test
    void valueSentToSafeWithColoredEggs() {
        InputReader inputReader = new ResourceInputReader<>(SafeCrackingPuzzle.class);

        var puzzle = new SafeCrackingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(3L, output.partTwo());
    }

    @Test
    void valueSentToSafeStartsFromColoredEggs() {
        InputReader inputReader = new StringInputReader("inc a");

        var puzzle = new SafeCrackingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(13L, output.partTwo());
    }
}
