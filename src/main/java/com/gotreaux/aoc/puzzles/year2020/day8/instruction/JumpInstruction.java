package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record JumpInstruction(int offset) implements Instruction<Register> {

    static final String LABEL = "jmp";

    static JumpInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new JumpInstruction(tokens.getInt(1));
    }

    @Override
    public int advance(int instructionPointer, Registers<Register> registers) {
        return Math.addExact(instructionPointer, offset);
    }
}
