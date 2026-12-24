package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.vm.Instruction;

public final class InstructionFactory {

    private InstructionFactory() {}

    public static Instruction<Register> of(String line) {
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

    static Register parseJumpRegister(String token) {
        if (token.length() != 2 || token.charAt(token.length() - 1) != ',') {
            throw new IllegalArgumentException("Invalid register token: " + token);
        }
        var register = EnumUtils.ofNullable(Register.class, token.charAt(0));
        if (register == null) {
            throw new IllegalArgumentException("Invalid register: " + token);
        }
        return register;
    }
}
