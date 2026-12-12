package com.gotreaux.aoc.puzzles.year2026.day11;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

record IntervalSet(List<Interval> intervals) {

    @Override
    public List<Interval> intervals() {
        return List.copyOf(intervals);
    }

    static IntervalSet of(long value) {
        return new IntervalSet(List.of(Interval.of(value)));
    }

    static IntervalSet of(Stream<Interval> intervals) {
        List<Interval> merged = new ArrayList<>();
        for (var interval : intervals.sorted().toList()) {
            if (!merged.isEmpty() && merged.getLast().touches(interval)) {
                merged.add(merged.removeLast().merge(interval));
            } else {
                merged.add(interval);
            }
        }
        return new IntervalSet(merged);
    }

    IntervalSet flatMap(Function<Interval, Stream<Interval>> mapper) {
        return of(intervals.stream().flatMap(mapper));
    }

    long size() {
        return intervals.stream().mapToLong(Interval::size).reduce(0L, Math::addExact);
    }
}
