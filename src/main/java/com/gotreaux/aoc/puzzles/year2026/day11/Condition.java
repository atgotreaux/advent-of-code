package com.gotreaux.aoc.puzzles.year2026.day11;

import java.util.Optional;
import java.util.function.LongPredicate;

record Condition(Comparison comparison, long threshold) implements LongPredicate {

    @Override
    public boolean test(long acc) {
        return comparison.test(acc, threshold);
    }

    Optional<Interval> satisfying(Interval interval) {
        return comparison.satisfying(interval, threshold);
    }

    Optional<Interval> violating(Interval interval) {
        return comparison.violating(interval, threshold);
    }
}
