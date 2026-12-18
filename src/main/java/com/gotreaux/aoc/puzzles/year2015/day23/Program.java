package com.gotreaux.aoc.puzzles.year2015.day23;

import com.gotreaux.aoc.puzzles.year2015.day23.instruction.Instruction;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

record Program(List<Instruction> instructions) {

    Map<String, Integer> run(Map<String, Integer> registers) {
        Map<String, Integer> result = new HashMap<>(registers);

        var instructionIndex = 0;
        while (instructionIndex >= 0 && instructionIndex < instructions.size()) {
            var instruction = instructions.get(instructionIndex);

            result = instruction.execute(result);

            instructionIndex = instruction.advance(instructionIndex, result);
        }

        return result;
    }
}
