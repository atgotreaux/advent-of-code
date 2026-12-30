package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.List;
import java.util.function.LongUnaryOperator;

record LogisticsSoftware(List<Instruction> instructions) implements LongUnaryOperator {

    @Override
    public long applyAsLong(long operand) {
        var result = operand;
        for (var instruction : instructions) {
            result = instruction.applyAsLong(result);
        }
        return result;
    }

    RangeSet preimage(long output) {
        var inputs = RangeSet.of(output);
        for (var instruction : instructions.reversed()) {
            inputs = inputs.flatMap(instruction::preimage);
        }
        return inputs;
    }
}
