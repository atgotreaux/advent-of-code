package com.gotreaux.aoc.input.reader;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.puzzles.year2026.day10.IcyExpansePuzzle;
import org.junit.jupiter.api.Test;

class InputReaderTest {

    @Test
    void getInputGroups() {
        InputReader inputReader = new ResourceInputReader<>(IcyExpansePuzzle.class);

        assertEquals(3, inputReader.getInputGroups().size());
    }
}
