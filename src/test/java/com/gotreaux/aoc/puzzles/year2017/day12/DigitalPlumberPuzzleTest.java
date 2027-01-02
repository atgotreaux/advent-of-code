package com.gotreaux.aoc.puzzles.year2017.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class DigitalPlumberPuzzleTest {

    @Test
    void programsInGroupWithZero() {
        InputReader inputReader = new ResourceInputReader<>(DigitalPlumberPuzzle.class);

        var puzzle = new DigitalPlumberPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(6, output.partOne());
    }

    @Test
    void totalGroups() {
        InputReader inputReader = new ResourceInputReader<>(DigitalPlumberPuzzle.class);

        var puzzle = new DigitalPlumberPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(2, output.partTwo());
    }
}
