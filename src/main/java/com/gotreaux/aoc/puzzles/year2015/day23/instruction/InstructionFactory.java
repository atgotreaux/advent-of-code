package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

public final class InstructionFactory {

    private InstructionFactory() {}

    public static Instruction of(String line) {
        return switch (line) {
            case String s when s.startsWith(HalfInstruction.LABEL) -> HalfInstruction.of(s);
            case String s when s.startsWith(TripleInstruction.LABEL) -> TripleInstruction.of(s);
            case String s when s.startsWith(IncrementInstruction.LABEL) ->
                    IncrementInstruction.of(s);
            case String s when s.startsWith(JumpInstruction.LABEL) -> JumpInstruction.of(s);
            case String s when s.startsWith(JumpIfEvenInstruction.LABEL) ->
                    JumpIfEvenInstruction.of(s);
            case String s when s.startsWith(JumpIfOneInstruction.LABEL) ->
                    JumpIfOneInstruction.of(s);
            default -> throw new IllegalArgumentException("Unknown instruction: " + line);
        };
    }
}
