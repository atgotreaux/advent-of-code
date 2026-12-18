package com.gotreaux.aoc.puzzles.year2015.day23;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.puzzles.year2015.day23.instruction.InstructionFactory;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ProgramTest {

    @Test
    void run() {
        InputReader inputReader = new ResourceInputReader<>(OpeningTuringLockPuzzle.class);

        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        var program = new Program(instructions);
        var results = program.run(Map.of("a", 0, "b", 0));

        assertEquals(2, results.get("a"));
    }
}
