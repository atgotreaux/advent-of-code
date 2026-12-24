package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record AccumulateInstruction(long value) implements Instruction<Register> {

    static final String LABEL = "acc";

    static AccumulateInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new AccumulateInstruction(tokens.getLong(1));
    }

    @Override
    public void execute(Registers<Register> registers) {
        registers.add(Register.ACCUMULATOR, value);
    }
}
