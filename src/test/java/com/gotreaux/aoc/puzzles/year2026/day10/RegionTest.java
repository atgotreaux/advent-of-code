package com.gotreaux.aoc.puzzles.year2026.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class RegionTest {

    @Test
    void fewestIndividualInstructions() {
        InputReader inputReader = new ResourceInputReader<>(IcyExpansePuzzle.class);

        var groups = inputReader.getInputGroups();

        var first = Region.of(groups.getFirst());
        var second = Region.of(groups.get(1));
        var third = Region.of(groups.getLast());

        assertEquals(28L, first.fewestIndividualInstructions());
        assertEquals(36L, second.fewestIndividualInstructions());
        assertEquals(48L, third.fewestIndividualInstructions());
    }

    @Test
    void fewestBroadcastInstructions() {
        InputReader inputReader = new ResourceInputReader<>(IcyExpansePuzzle.class);

        var groups = inputReader.getInputGroups();

        var first = Region.of(groups.getFirst());
        var second = Region.of(groups.get(1));
        var third = Region.of(groups.getLast());

        assertEquals(21L, first.fewestBroadcastInstructions());
        assertEquals(16L, second.fewestBroadcastInstructions());
        assertEquals(34L, third.fewestBroadcastInstructions());
    }
}
