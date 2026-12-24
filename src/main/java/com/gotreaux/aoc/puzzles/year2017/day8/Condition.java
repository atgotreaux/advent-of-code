package com.gotreaux.aoc.puzzles.year2017.day8;

import com.gotreaux.aoc.utils.vm.registers.Registers;

record Condition(String register, ComparisonOperator operator, long value) {

    boolean test(Registers<String> registers) {
        return operator.evaluate(registers.get(register), value);
    }
}
