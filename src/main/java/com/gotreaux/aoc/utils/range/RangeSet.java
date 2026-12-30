package com.gotreaux.aoc.utils.range;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public record RangeSet(List<Range> ranges) {

    public RangeSet {
        ranges = merge(ranges);
    }

    @Override
    public List<Range> ranges() {
        return List.copyOf(ranges);
    }

    public static RangeSet of(long value) {
        return of(Range.of(value));
    }

    public static RangeSet of(Range range) {
        return new RangeSet(List.of(range));
    }

    public static RangeSet of(Collection<Range> ranges) {
        return new RangeSet(List.copyOf(ranges));
    }

    public RangeSet flatMap(Function<Range, Collection<Range>> mapper) {
        return new RangeSet(
                ranges.stream().flatMap(range -> mapper.apply(range).stream()).toList());
    }

    public RangeSet complement(Range bounds) {
        List<Range> gaps = new ArrayList<>();
        var next = bounds.start();

        for (var range : ranges) {
            if (range.start() > bounds.end()) {
                break;
            }
            if (range.start() > next) {
                gaps.add(new Range(next, range.start() - 1L));
            }
            if (range.end() >= bounds.end()) {
                return new RangeSet(gaps);
            }
            next = Math.max(next, range.end() + 1L);
        }
        gaps.add(new Range(next, bounds.end()));

        return new RangeSet(gaps);
    }

    public boolean contains(long value) {
        return ranges.stream().anyMatch(range -> range.contains(value));
    }

    public long min() {
        return ranges.getFirst().start();
    }

    public long size() {
        return ranges.stream().mapToLong(Range::size).reduce(0L, Math::addExact);
    }

    private static List<Range> merge(Collection<Range> ranges) {
        List<Range> merged = new ArrayList<>();

        for (var range : ranges.stream().sorted().toList()) {
            if (!merged.isEmpty() && merged.getLast().touches(range)) {
                merged.add(merged.removeLast().merge(range));
            } else {
                merged.add(range);
            }
        }

        return List.copyOf(merged);
    }
}
