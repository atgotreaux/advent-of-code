package com.gotreaux.aoc.puzzles.year2017.day13;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class PacketScannersPuzzleTest {

    @Test
    void tripSeverity() {
        InputReader inputReader = new ResourceInputReader<>(PacketScannersPuzzle.class);

        var puzzle = new PacketScannersPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(24, output.partOne());
    }

    @Test
    void lowestSafeDelay() {
        InputReader inputReader = new ResourceInputReader<>(PacketScannersPuzzle.class);

        var puzzle = new PacketScannersPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(10, output.partTwo());
    }
}
