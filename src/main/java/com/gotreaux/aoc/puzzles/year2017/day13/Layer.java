package com.gotreaux.aoc.puzzles.year2017.day13;

import com.gotreaux.aoc.utils.parse.Tokens;

record Layer(int depth, int range) {

    static Layer of(String line) {
        var tokens = Tokens.splitExact(line, ": ", 2);

        var depth = tokens.getInt(0);
        var range = tokens.getInt(1);

        return new Layer(depth, range);
    }

    Layer {
        if (depth < 0) {
            throw new IllegalArgumentException("Layer depth must not be negative");
        }
        if (range < 1) {
            throw new IllegalArgumentException("Layer range must be at least one");
        }
    }

    boolean catchesPacket(int delay) {
        return Math.addExact(delay, depth) % scannerPeriod() == 0;
    }

    private int scannerPeriod() {
        return range == 1 ? 1 : Math.multiplyExact(2, range - 1);
    }

    int severity() {
        return Math.multiplyExact(depth, range);
    }
}
