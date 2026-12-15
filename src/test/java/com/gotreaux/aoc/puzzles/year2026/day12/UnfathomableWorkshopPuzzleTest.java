package com.gotreaux.aoc.puzzles.year2026.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class UnfathomableWorkshopPuzzleTest {

    @Test
    void fewestStepsToReceivingDepartment() {
        InputReader inputReader = new ResourceInputReader<>(UnfathomableWorkshopPuzzle.class);

        var puzzle = new UnfathomableWorkshopPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(19472200L, output.partOne());
    }
}
