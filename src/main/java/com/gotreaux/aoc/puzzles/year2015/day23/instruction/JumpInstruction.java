package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import java.util.Map;

public record JumpInstruction(int offset) implements Instruction {

    static final String LABEL = "jmp";

    static JumpInstruction of(String line) {
        var parts = line.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid instruction length: " + line);
        }
        if (!parts[0].equals(LABEL)) {
            throw new IllegalArgumentException("Invalid instruction label: " + line);
        }

        var offset = Integer.parseInt(parts[1]);

        return new JumpInstruction(offset);
    }

    public JumpInstruction {
        if (offset == 0) {
            throw new IllegalArgumentException("Jump offset cannot be zero");
        }
    }

    @Override
    public int advance(int instructionIndex, Map<String, Integer> registers) {
        return instructionIndex + offset;
    }

    @Override
    public Map<String, Integer> execute(Map<String, Integer> registers) {
        return registers;
    }
}
