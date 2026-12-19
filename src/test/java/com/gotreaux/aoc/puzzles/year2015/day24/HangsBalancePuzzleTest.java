package com.gotreaux.aoc.puzzles.year2015.day24;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class HangsBalancePuzzleTest {

    @Test
    void minQuantumEngtanglementOfThreeGroups() {
        InputReader inputReader = new ResourceInputReader<>(HangsBalancePuzzle.class);

        var puzzle = new HangsBalancePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(99L, output.partOne());
    }

    @Test
    void minQuantumEngtanglementOfFourGroups() {
        InputReader inputReader = new ResourceInputReader<>(HangsBalancePuzzle.class);

        var puzzle = new HangsBalancePuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(44L, output.partTwo());
    }
}
