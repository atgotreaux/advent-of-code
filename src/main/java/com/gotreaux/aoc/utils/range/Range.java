package com.gotreaux.aoc.utils.range;

import com.gotreaux.aoc.utils.parse.Tokens;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.LongStream;

public record Range(long start, long end) implements Comparable<Range> {

    private static final String DELIMITER = "-";
    private static final Comparator<Range> COMPARATOR =
            Comparator.comparingLong(Range::start).thenComparingLong(Range::end);

    public Range {
        if (start > end) {
            throw new IllegalArgumentException("Range must be ordered");
        }
    }

    public static Range of(long value) {
        return new Range(value, value);
    }

    public static Range ofSize(long start, long size) {
        if (size < 1L) {
            throw new IllegalArgumentException("Range size must be positive: %d".formatted(size));
        }

        return new Range(start, Math.addExact(start, size - 1L));
    }

    public static Range of(String line) {
        var tokens = Tokens.splitExact(line, DELIMITER, 2);

        var start = tokens.getLong(0);
        var end = tokens.getLong(1);

        return new Range(start, end);
    }

    public long size() {
        return Math.addExact(Math.subtractExact(end, start), 1L);
    }

    public LongStream stream() {
        return LongStream.rangeClosed(start, end);
    }

    public boolean contains(long value) {
        return start <= value && value <= end;
    }

    public boolean contains(Range other) {
        return start <= other.start() && other.end() <= end;
    }

    public boolean overlaps(Range other) {
        return start <= other.end() && other.start() <= end;
    }

    boolean touches(Range other) {
        return overlaps(other) || Math.max(start, other.start()) - 1L == Math.min(end, other.end());
    }

    public Range merge(Range other) {
        return new Range(Math.min(start, other.start()), Math.max(end, other.end()));
    }

    public Range shift(long offset) {
        return new Range(Math.addExact(start, offset), Math.addExact(end, offset));
    }

    public Range reflect(long pivot) {
        return new Range(Math.subtractExact(pivot, end), Math.subtractExact(pivot, start));
    }

    public Optional<Range> intersect(Range other) {
        return atLeast(other.start()).flatMap(range -> range.atMost(other.end()));
    }

    public Optional<Range> atMost(long max) {
        return start > max ? Optional.empty() : Optional.of(new Range(start, Math.min(end, max)));
    }

    public Optional<Range> atLeast(long min) {
        return end < min ? Optional.empty() : Optional.of(new Range(Math.max(start, min), end));
    }

    @Override
    public int compareTo(Range other) {
        return COMPARATOR.compare(this, other);
    }
}
