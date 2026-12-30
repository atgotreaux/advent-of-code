package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.range.Range;
import java.util.Optional;
import java.util.function.LongPredicate;

record Condition(Comparison comparison, long threshold) implements LongPredicate {

    @Override
    public boolean test(long value) {
        return comparison.test(value, threshold);
    }

    Optional<Range> satisfying(Range range) {
        return comparison.satisfying(range, threshold);
    }

    Optional<Range> violating(Range range) {
        return comparison.violating(range, threshold);
    }
}
