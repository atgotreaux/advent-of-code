package com.gotreaux.aoc.puzzles.year2016.day12.instruction;

import com.gotreaux.aoc.puzzles.year2016.day12.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record DecrementInstruction(Register register) implements Instruction<Register> {

    static final String LABEL = "dec";

    static DecrementInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new DecrementInstruction(tokens.getCharEnum(1, Register.class));
    }

    @Override
    public void execute(Registers<Register> registers) {
        registers.decrement(register);
    }
}
