package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.assembunny.Register;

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
            case String s when s.startsWith(ToggleInstruction.LABEL) -> ToggleInstruction.of(s);
            case String s when s.startsWith(TransmitInstruction.LABEL) -> TransmitInstruction.of(s);
            default -> throw new IllegalArgumentException("Unknown instruction: " + line);
        };
    }
}
