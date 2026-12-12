package com.gotreaux.aoc.puzzles.year2026.day11;

enum Operation {
    ADD,
    SUBTRACT_FROM;

    long apply(long acc, long operand) {
        return switch (this) {
            case ADD -> Math.addExact(acc, operand);
            case SUBTRACT_FROM -> Math.subtractExact(operand, acc);
        };
    }

    Interval invert(Interval outputs, long operand) {
        return switch (this) {
            case ADD -> outputs.shift(Math.negateExact(operand));
            case SUBTRACT_FROM -> outputs.reflect(operand);
        };
    }
}
