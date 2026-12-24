package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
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

    public JumpInstruction {
        if (offset == 0) {
            throw new IllegalArgumentException("Jump offset cannot be zero");
        }
    }

    @Override
    public int advance(int instructionPointer, Registers<Register> registers) {
        return Math.addExact(instructionPointer, offset);
    }
}
