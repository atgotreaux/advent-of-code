package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;

public record NoOpInstruction() implements Instruction<Register> {

    static final String LABEL = "noop";

    static NoOpInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 1);
        tokens.requireToken(0, LABEL);

        return new NoOpInstruction();
    }
}
