package com.gotreaux.aoc.puzzles.year2026.day6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class ObscuredAirfieldPuzzleTest {

    @Test
    void middleLightId() {
        InputReader inputReader = new ResourceInputReader<>(ObscuredAirfieldPuzzle.class);

        var puzzle = new ObscuredAirfieldPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(6, output.partOne());
    }

    @Test
    void targetLightCoordinates() {
        InputReader inputReader = new ResourceInputReader<>(ObscuredAirfieldPuzzle.class);

        var puzzle = new ObscuredAirfieldPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals("12,22", output.partTwo());
    }
}
