package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record JumpIfEvenInstruction(Register register, int offset)
        implements Instruction<Register> {

    static final String LABEL = "jie";

    static JumpIfEvenInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);
        tokens.requireToken(0, LABEL);

        return new JumpIfEvenInstruction(
                tokens.parse(1, InstructionFactory::parseJumpRegister), tokens.getInt(2));
    }

    public JumpIfEvenInstruction {
        if (offset == 0) {
            throw new IllegalArgumentException("Jump offset cannot be zero");
        }
    }

    @Override
    public int advance(int instructionPointer, Registers<Register> registers) {
        return registers.get(register) % 2L == 0L
                ? Math.addExact(instructionPointer, offset)
                : Math.incrementExact(instructionPointer);
    }
}
