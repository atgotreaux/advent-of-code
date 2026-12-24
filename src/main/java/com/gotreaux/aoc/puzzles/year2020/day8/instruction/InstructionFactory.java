package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
import com.gotreaux.aoc.utils.vm.Instruction;

public final class InstructionFactory {

    private InstructionFactory() {}

    public static Instruction<Register> of(String line) {
        return switch (line) {
            case String s when s.startsWith(AccumulateInstruction.LABEL) ->
                    AccumulateInstruction.of(s);
            case String s when s.startsWith(JumpInstruction.LABEL) -> JumpInstruction.of(s);
            case String s when s.startsWith(NoOpInstruction.LABEL) -> NoOpInstruction.of(s);
            default -> throw new IllegalArgumentException("Unknown instruction: " + line);
        };
    }
}
