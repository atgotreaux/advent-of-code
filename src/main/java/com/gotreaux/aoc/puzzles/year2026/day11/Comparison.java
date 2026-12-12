package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.enums.LabeledEnum;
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

    Optional<Interval> satisfying(Interval interval, long threshold) {
        return switch (this) {
            case LESS_THAN -> interval.atMost(Math.subtractExact(threshold, 1L));
            case GREATER_THAN -> interval.atLeast(Math.addExact(threshold, 1L));
        };
    }

    Optional<Interval> violating(Interval interval, long threshold) {
        return switch (this) {
            case LESS_THAN -> interval.atLeast(threshold);
            case GREATER_THAN -> interval.atMost(threshold);
        };
    }
}
