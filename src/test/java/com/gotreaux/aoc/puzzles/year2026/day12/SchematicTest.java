package com.gotreaux.aoc.puzzles.year2026.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class SchematicTest {

    @Test
    void fewestStepsWithoutExpansion() {
        InputReader inputReader = new ResourceInputReader<>(UnfathomableWorkshopPuzzle.class);

        var schematic = Schematic.of(inputReader.getInputGroups());

        assertEquals(40L, schematic.fewestSteps('T', 0));
    }
}
