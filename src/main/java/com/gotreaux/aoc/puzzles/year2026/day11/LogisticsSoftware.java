package com.gotreaux.aoc.puzzles.year2026.day11;

import java.util.List;
import java.util.function.LongUnaryOperator;

record LogisticsSoftware(List<Instruction> instructions) implements LongUnaryOperator {

    @Override
    public long applyAsLong(long acc) {
        var result = acc;
        for (var instruction : instructions) {
            result = instruction.applyAsLong(result);
        }
        return result;
    }

    IntervalSet preimage(long output) {
        var inputs = IntervalSet.of(output);
        for (var instruction : instructions.reversed()) {
            inputs = inputs.flatMap(instruction::preimage);
        }
        return inputs;
    }
}
