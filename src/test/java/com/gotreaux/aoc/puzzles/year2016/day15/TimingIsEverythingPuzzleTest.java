package com.gotreaux.aoc.puzzles.year2016.day15;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class TimingIsEverythingPuzzleTest {

    @Test
    void firstCapsulePressTime() {
        InputReader inputReader = new ResourceInputReader<>(TimingIsEverythingPuzzle.class);

        var puzzle = new TimingIsEverythingPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(5L, output.partOne());
    }
}
