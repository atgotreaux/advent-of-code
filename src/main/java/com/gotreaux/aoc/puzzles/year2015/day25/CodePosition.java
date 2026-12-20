package com.gotreaux.aoc.puzzles.year2015.day25;

import com.gotreaux.aoc.utils.math.MathUtils;
import java.math.BigInteger;
import java.util.regex.Pattern;

record CodePosition(long row, long column) {

    private static final Pattern PATTERN =
            Pattern.compile("row (?<row>\\d+), column (?<column>\\d+)");

    static CodePosition of(String input) {
        var matcher = PATTERN.matcher(input);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid grid position: %s".formatted(input));
        }

        var row = Long.parseLong(matcher.group("row"));
        if (row < 1) {
            throw new IllegalArgumentException("Invalid row: %s".formatted(row));
        }
        var column = Long.parseLong(matcher.group("column"));
        if (column < 1) {
            throw new IllegalArgumentException("Invalid column: %s".formatted(column));
        }

        return new CodePosition(row, column);
    }

    BigInteger stepsFromStart() {
        var steps = Math.addExact(MathUtils.consecutiveSum(row + column - 2L), column - 1L);

        return BigInteger.valueOf(steps);
    }
}
