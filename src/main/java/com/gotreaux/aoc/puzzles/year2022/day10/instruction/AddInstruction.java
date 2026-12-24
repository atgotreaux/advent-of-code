package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record AddInstruction(long addend) implements Instruction<Register> {

    static final String LABEL = "addx";

    static AddInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new AddInstruction(tokens.getLong(1));
    }

    @Override
    public void execute(Registers<Register> registers) {
        registers.add(Register.X, addend);
    }
}
