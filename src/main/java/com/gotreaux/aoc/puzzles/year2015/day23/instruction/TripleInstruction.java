package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import java.util.Map;
import java.util.stream.Collectors;

public record TripleInstruction(String register) implements Instruction {

    static final String LABEL = "tpl";

    static TripleInstruction of(String line) {
        var parts = line.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid instruction length: " + line);
        }
        if (!parts[0].equals(LABEL)) {
            throw new IllegalArgumentException("Invalid instruction label: " + line);
        }

        return new TripleInstruction(parts[1]);
    }

    @Override
    public int advance(int instructionIndex, Map<String, Integer> registers) {
        return instructionIndex + 1;
    }

    @Override
    public Map<String, Integer> execute(Map<String, Integer> registers) {
        return registers.entrySet().stream()
                .map(e -> e.getKey().equals(register) ? Map.entry(e.getKey(), e.getValue() * 3) : e)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
