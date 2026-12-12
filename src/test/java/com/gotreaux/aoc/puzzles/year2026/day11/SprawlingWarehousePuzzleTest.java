package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class SprawlingWarehousePuzzleTest {

    @Test
    void locationOfItem2026() {
        InputReader inputReader = new ResourceInputReader<>(SprawlingWarehousePuzzle.class);

        var puzzle = new SprawlingWarehousePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(3545L, output.partOne());
    }

    @Test
    void locationsProducingItem2026() {
        InputReader inputReader = new ResourceInputReader<>(SprawlingWarehousePuzzle.class);

        var puzzle = new SprawlingWarehousePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(40L, output.partTwo());
    }
}
