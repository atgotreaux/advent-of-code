package com.gotreaux.aoc.puzzles.year2026.day4;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.List;
import java.util.stream.IntStream;

record Barcode(List<Instruction> instructions) {

    static Barcode of(CharSequence sequence) {
        var instructions =
                sequence.chars()
                        .mapToObj(codePoint -> EnumUtils.of(Instruction.class, (char) codePoint))
                        .toList();

        return new Barcode(instructions);
    }

    Barcode {
        if (instructions.isEmpty()) {
            throw new IllegalArgumentException("Barcode cannot be empty");
        }
    }

    int shortestInstructionCount() {
        return IntStream.rangeClosed(1, instructions.size())
                .filter(this::canRepeatWithPeriod)
                .findFirst()
                .orElseThrow();
    }

    private boolean canRepeatWithPeriod(int period) {
        return IntStream.range(0, period).allMatch(offset -> isConsistentAtOffset(offset, period));
    }

    private boolean isConsistentAtOffset(int offset, int period) {
        var distinctColors =
                IntStream.iterate(offset, i -> i < instructions.size(), i -> i + period)
                        .mapToObj(instructions::get)
                        .filter(instruction -> instruction != Instruction.ILLEGIBLE)
                        .distinct()
                        .limit(2)
                        .count();

        return distinctColors <= 1;
    }
}
