package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import java.util.Map;

public record JumpIfEvenInstruction(String register, int offset) implements Instruction {

    static final String LABEL = "jie";

    static JumpIfEvenInstruction of(String line) {
        var parts = line.split(" ");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid instruction length: " + line);
        }
        if (!parts[0].equals(LABEL)) {
            throw new IllegalArgumentException("Invalid instruction label: " + line);
        }

        var register = parts[1].substring(0, 1);
        var offset = Integer.parseInt(parts[2]);

        return new JumpIfEvenInstruction(register, offset);
    }

    public JumpIfEvenInstruction {
        if (offset == 0) {
            throw new IllegalArgumentException("Jump offset cannot be zero");
        }
    }

    @Override
    public int advance(int instructionIndex, Map<String, Integer> registers) {
        if (registers.get(register) % 2 == 0) {
            return instructionIndex + offset;
        }
        return instructionIndex + 1;
    }

    @Override
    public Map<String, Integer> execute(Map<String, Integer> registers) {
        return registers;
    }
}
