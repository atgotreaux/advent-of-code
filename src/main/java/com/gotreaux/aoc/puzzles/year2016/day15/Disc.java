package com.gotreaux.aoc.puzzles.year2016.day15;

import com.gotreaux.aoc.utils.math.Congruence;
import com.gotreaux.aoc.utils.regex.PatternUtils;
import java.util.regex.Pattern;

record Disc(int positions, int startPosition) {

    private static final Pattern PATTERN =
            Pattern.compile(
                    "Disc #\\d+ has (?<positions>\\d+) positions; at time=0, it is at position (?<startPosition>\\d+)\\.");

    static Disc of(CharSequence line) {
        var matcher = PatternUtils.requireMatch(PATTERN, line);

        var positions = Integer.parseInt(matcher.group("positions"));
        var startPosition = Integer.parseInt(matcher.group("startPosition"));

        return new Disc(positions, startPosition);
    }

    Disc {
        if (positions < 1) {
            throw new IllegalArgumentException("Disc must have at least one position");
        }
        if (startPosition < 0 || startPosition >= positions) {
            throw new IllegalArgumentException(
                    "Disc start position must be between 0 and positions - 1");
        }
    }

    Congruence alignmentAtDepth(int depth) {
        return new Congruence(-startPosition - depth, positions);
    }
}
