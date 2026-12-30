package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.enums.LabeledEnum;
import com.gotreaux.aoc.utils.range.Range;
import java.util.Optional;

enum Comparison implements LabeledEnum<String> {
    LESS_THAN("<"),
    GREATER_THAN(">");

    private final String label;

    Comparison(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    boolean test(long acc, long threshold) {
        return switch (this) {
            case LESS_THAN -> acc < threshold;
            case GREATER_THAN -> acc > threshold;
        };
    }

    Optional<Range> satisfying(Range range, long threshold) {
        return switch (this) {
            case LESS_THAN -> range.atMost(Math.subtractExact(threshold, 1L));
            case GREATER_THAN -> range.atLeast(Math.addExact(threshold, 1L));
        };
    }

    Optional<Range> violating(Range range, long threshold) {
        return switch (this) {
            case LESS_THAN -> range.atLeast(threshold);
            case GREATER_THAN -> range.atMost(threshold);
        };
    }
}
