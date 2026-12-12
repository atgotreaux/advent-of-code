package com.gotreaux.aoc.puzzles.year2026.day11;

import java.util.Comparator;
import java.util.Optional;

record Interval(long start, long end) implements Comparable<Interval> {

    Interval {
        if (start > end) {
            throw new IllegalArgumentException("Interval must be ordered");
        }
    }

    static Interval of(long value) {
        return new Interval(value, value);
    }

    long size() {
        return Math.addExact(Math.subtractExact(end, start), 1L);
    }

    Interval shift(long offset) {
        return new Interval(Math.addExact(start, offset), Math.addExact(end, offset));
    }

    Interval reflect(long pivot) {
        return new Interval(Math.subtractExact(pivot, end), Math.subtractExact(pivot, start));
    }

    Optional<Interval> atMost(long max) {
        return start > max
                ? Optional.empty()
                : Optional.of(new Interval(start, Math.min(end, max)));
    }

    Optional<Interval> atLeast(long min) {
        return end < min ? Optional.empty() : Optional.of(new Interval(Math.max(start, min), end));
    }

    boolean touches(Interval other) {
        return start <= Math.addExact(other.end(), 1L) && other.start() <= Math.addExact(end, 1L);
    }

    Interval merge(Interval other) {
        return new Interval(Math.min(start, other.start()), Math.max(end, other.end()));
    }

    @Override
    public int compareTo(Interval other) {
        return Comparator.comparingLong(Interval::start)
                .thenComparingLong(Interval::end)
                .compare(this, other);
    }
}
