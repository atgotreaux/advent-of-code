package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record IncrementInstruction(Register register) implements Instruction<Register> {

    static final String LABEL = "inc";

    static IncrementInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new IncrementInstruction(tokens.getCharEnum(1, Register.class));
    }

    @Override
    public void execute(Registers<Register> registers) {
        registers.increment(register);
    }
}
