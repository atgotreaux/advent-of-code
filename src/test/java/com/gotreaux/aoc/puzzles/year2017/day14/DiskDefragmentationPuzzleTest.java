package com.gotreaux.aoc.puzzles.year2017.day14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import org.junit.jupiter.api.Test;

class DiskDefragmentationPuzzleTest {

    @Test
    void numberOfUsedSquares() {
        InputReader inputReader = new StringInputReader("flqrgnkx");

        var puzzle = new DiskDefragmentationPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(8108, output.partOne());
    }

    @Test
    void numberOfRegions() {
        InputReader inputReader = new StringInputReader("flqrgnkx");

        var puzzle = new DiskDefragmentationPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(1242, output.partTwo());
    }
}
