package com.gotreaux.aoc.puzzles.year2026.day8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class WordPassPuzzleTest {

    @Test
    void password() {
        InputReader inputReader = new ResourceInputReader<>(WordPassPuzzle.class);

        var puzzle = new WordPassPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals("dceacbed", output.partOne());
    }

    @Test
    void shiftedPassword() {
        InputReader inputReader = new ResourceInputReader<>(WordPassPuzzle.class);

        var puzzle = new WordPassPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals("edebcaac", output.partTwo());
    }
}
