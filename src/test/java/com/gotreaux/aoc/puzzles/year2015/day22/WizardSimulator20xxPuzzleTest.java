package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class WizardSimulator20xxPuzzleTest {

    @Test
    void leastManaToWinNormalDifficulty() {
        InputReader inputReader = new ResourceInputReader<>(WizardSimulator20xxPuzzle.class);

        var puzzle = new WizardSimulator20xxPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(212L, output.partOne());
    }

    @Test
    void leastManaToWinHardDifficulty() {
        InputReader inputReader = new ResourceInputReader<>(WizardSimulator20xxPuzzle.class);

        var puzzle = new WizardSimulator20xxPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(212L, output.partTwo());
    }
}
