package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;

public record NoOpInstruction(int argument) implements Instruction<Register> {

    static final String LABEL = "nop";

    static NoOpInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new NoOpInstruction(tokens.getInt(1));
    }
}
