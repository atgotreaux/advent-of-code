package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class RadioisotopeThermoelectricGeneratorsPuzzleTest {

    @Test
    void minimumNumberOfSteps() {
        InputReader inputReader =
                new ResourceInputReader<>(RadioisotopeThermoelectricGeneratorsPuzzle.class);

        var puzzle = new RadioisotopeThermoelectricGeneratorsPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(11, output.partOne());
    }
}
