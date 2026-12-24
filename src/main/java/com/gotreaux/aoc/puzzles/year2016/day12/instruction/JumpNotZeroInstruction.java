package com.gotreaux.aoc.puzzles.year2016.day12.instruction;

import com.gotreaux.aoc.puzzles.year2016.day12.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record JumpNotZeroInstruction(Operand<Register> condition, Operand<Register> offset)
        implements Instruction<Register> {

    static final String LABEL = "jnz";

    static JumpNotZeroInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);
        tokens.requireToken(0, LABEL);

        return new JumpNotZeroInstruction(
                tokens.parse(1, token -> Operand.of(token, Register.class)),
                tokens.parse(2, token -> Operand.of(token, Register.class)));
    }

    @Override
    public int advance(int instructionPointer, Registers<Register> registers) {
        return condition.resolve(registers) != 0L
                ? Math.addExact(instructionPointer, Math.toIntExact(offset.resolve(registers)))
                : Math.incrementExact(instructionPointer);
    }
}
