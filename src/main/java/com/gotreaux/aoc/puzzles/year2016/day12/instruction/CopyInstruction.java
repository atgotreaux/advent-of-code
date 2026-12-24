package com.gotreaux.aoc.puzzles.year2016.day12.instruction;

import com.gotreaux.aoc.puzzles.year2016.day12.Register;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

public record CopyInstruction(Operand<Register> source, Register target)
        implements Instruction<Register> {

    static final String LABEL = "cpy";

    static CopyInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);
        tokens.requireToken(0, LABEL);

        return new CopyInstruction(
                tokens.parse(1, token -> Operand.of(token, Register.class)),
                tokens.getCharEnum(2, Register.class));
    }

    @Override
    public void execute(Registers<Register> registers) {
        registers.set(target, source.resolve(registers));
    }
}
