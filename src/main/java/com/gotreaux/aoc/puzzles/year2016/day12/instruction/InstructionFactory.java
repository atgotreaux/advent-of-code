package com.gotreaux.aoc.puzzles.year2016.day12.instruction;

import com.gotreaux.aoc.puzzles.year2016.day12.Register;
import com.gotreaux.aoc.utils.vm.Instruction;

public final class InstructionFactory {

    private InstructionFactory() {}

    public static Instruction<Register> of(String line) {
        return switch (line) {
            case String s when s.startsWith(CopyInstruction.LABEL) -> CopyInstruction.of(s);
            case String s when s.startsWith(IncrementInstruction.LABEL) ->
                    IncrementInstruction.of(s);
            case String s when s.startsWith(DecrementInstruction.LABEL) ->
                    DecrementInstruction.of(s);
            case String s when s.startsWith(JumpNotZeroInstruction.LABEL) ->
                    JumpNotZeroInstruction.of(s);
            default -> throw new IllegalArgumentException("Unknown instruction: " + line);
        };
    }
}
