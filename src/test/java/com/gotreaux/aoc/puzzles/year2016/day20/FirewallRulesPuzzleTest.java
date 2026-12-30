package com.gotreaux.aoc.puzzles.year2016.day20;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class FirewallRulesPuzzleTest {

    @Test
    void lowestValuedIp() {
        InputReader inputReader = new ResourceInputReader<>(FirewallRulesPuzzle.class);

        var puzzle = new FirewallRulesPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(3L, output.partOne());
    }

    @Test
    void numberOfAllowedIps() {
        InputReader inputReader = new ResourceInputReader<>(FirewallRulesPuzzle.class);

        var puzzle = new FirewallRulesPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(4_294_967_288L, output.partTwo());
    }
}
