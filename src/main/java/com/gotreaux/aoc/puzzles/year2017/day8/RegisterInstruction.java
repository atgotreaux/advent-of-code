package com.gotreaux.aoc.puzzles.year2017.day8;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record RegisterInstruction(String target, Operation operation, long amount, Condition condition)
        implements Instruction<String> {

    static RegisterInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 7);
        tokens.requireToken(3, "if");

        return new RegisterInstruction(
                tokens.get(0),
                tokens.getEnum(1, Operation.class),
                tokens.getLong(2),
                new Condition(
                        tokens.get(4),
                        tokens.getEnum(5, ComparisonOperator.class),
                        tokens.getLong(6)));
    }

    @Override
    public void execute(Registers<String> registers) {
        if (condition.test(registers)) {
            operation.apply(registers, target, amount);
        }
    }
}
