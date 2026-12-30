package com.gotreaux.aoc.utils.range;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class RangeTest {

    @Test
    void throwsIfStartIsGreaterThanEnd() {
        assertThrows(IllegalArgumentException.class, () -> new Range(10L, 5L));
    }

    @Test
    void ofSingleton() {
        assertEquals(new Range(42L, 42L), Range.of(42L));
    }

    @Test
    void ofSize() {
        assertEquals(new Range(3L, 7L), Range.ofSize(3L, 5L));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, -1L})
    void throwsIfSizeNotPositive(long size) {
        assertThrows(IllegalArgumentException.class, () -> Range.ofSize(3L, size));
        assertThrows(IllegalArgumentException.class, () -> Range.ofSize(Long.MIN_VALUE, size));
    }

    @Test
    void throwsIfSizeExceedsMaximumValue() {
        assertThrows(ArithmeticException.class, () -> Range.ofSize(Long.MAX_VALUE, 2L));
    }

    @Test
    void ofLine() {
        assertEquals(new Range(12L, 4_294_967_295L), Range.of("12-4294967295"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "5", "1-2-3", "a-b", "-5", "22-11"})
    void throwsIfInvalidLine(String line) {
        assertThrows(IllegalArgumentException.class, () -> Range.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideContains")
    void contains(Range range, long value, boolean expected) {
        assertEquals(expected, range.contains(value));
    }

    @ParameterizedTest
    @MethodSource("provideContainsRange")
    void containsRange(Range range, Range other, boolean expected) {
        assertEquals(expected, range.contains(other));
    }

    @Test
    void stream() {
        assertArrayEquals(new long[] {3L, 4L, 5L}, new Range(3L, 5L).stream().toArray());
    }

    @ParameterizedTest
    @MethodSource("provideOverlaps")
    void overlaps(Range first, Range second, boolean expected) {
        assertEquals(expected, first.overlaps(second));
        assertEquals(expected, second.overlaps(first));
    }

    @ParameterizedTest
    @MethodSource("provideSize")
    void size(Range range, long expected) {
        assertEquals(expected, range.size());
    }

    @ParameterizedTest
    @MethodSource("provideShift")
    void shift(Range range, long offset, Range expected) {
        assertEquals(expected, range.shift(offset));
    }

    @ParameterizedTest
    @MethodSource("provideReflect")
    void reflect(Range range, long pivot, Range expected) {
        assertEquals(expected, range.reflect(pivot));
    }

    @ParameterizedTest
    @MethodSource("provideIntersect")
    void intersect(Range first, Range second, Optional<Range> expected) {
        assertEquals(expected, first.intersect(second));
        assertEquals(expected, second.intersect(first));
    }

    @ParameterizedTest
    @MethodSource("provideAtMost")
    void atMost(Range range, long max, Optional<Range> expected) {
        assertEquals(expected, range.atMost(max));
    }

    @ParameterizedTest
    @MethodSource("provideAtLeast")
    void atLeast(Range range, long min, Optional<Range> expected) {
        assertEquals(expected, range.atLeast(min));
    }

    @ParameterizedTest
    @MethodSource("provideTouches")
    void touches(Range first, Range second, boolean expected) {
        assertEquals(expected, first.touches(second));
        assertEquals(expected, second.touches(first));
    }

    @ParameterizedTest
    @MethodSource("provideMerge")
    void merge(Range first, Range second, Range expected) {
        assertEquals(expected, first.merge(second));
    }

    @ParameterizedTest
    @MethodSource("provideCompareTo")
    void compareTo(Comparable<Range> first, Range second, int expectedSignum) {
        assertEquals(expectedSignum, Integer.signum(first.compareTo(second)));
    }

    private static Stream<Arguments> provideContains() {
        return Stream.of(
                Arguments.of(new Range(3L, 5L), 2L, false),
                Arguments.of(new Range(3L, 5L), 3L, true),
                Arguments.of(new Range(3L, 5L), 4L, true),
                Arguments.of(new Range(3L, 5L), 5L, true),
                Arguments.of(new Range(3L, 5L), 6L, false));
    }

    private static Stream<Arguments> provideContainsRange() {
        return Stream.of(
                Arguments.of(new Range(2L, 8L), new Range(3L, 7L), true),
                Arguments.of(new Range(4L, 6L), Range.of(6L), true),
                Arguments.of(new Range(4L, 6L), new Range(4L, 6L), true),
                Arguments.of(new Range(2L, 4L), new Range(6L, 8L), false),
                Arguments.of(new Range(2L, 3L), new Range(4L, 5L), false),
                Arguments.of(new Range(5L, 7L), new Range(7L, 9L), false),
                Arguments.of(new Range(3L, 7L), new Range(2L, 8L), false),
                Arguments.of(Range.of(6L), new Range(4L, 6L), false),
                Arguments.of(new Range(2L, 6L), new Range(4L, 8L), false));
    }

    private static Stream<Arguments> provideOverlaps() {
        return Stream.of(
                Arguments.of(Range.of(6L), new Range(4L, 6L), true),
                Arguments.of(new Range(3L, 5L), new Range(10L, 14L), false),
                Arguments.of(new Range(3L, 5L), new Range(6L, 8L), false),
                Arguments.of(new Range(3L, 5L), new Range(5L, 8L), true),
                Arguments.of(new Range(10L, 14L), new Range(12L, 18L), true),
                Arguments.of(new Range(10L, 20L), new Range(12L, 18L), true));
    }

    private static Stream<Arguments> provideSize() {
        return Stream.of(
                Arguments.of(Range.of(7L), 1L),
                Arguments.of(new Range(3L, 5L), 3L),
                Arguments.of(new Range(-5L, 5L), 11L));
    }

    private static Stream<Arguments> provideShift() {
        return Stream.of(
                Arguments.of(new Range(10L, 20L), 5L, new Range(15L, 25L)),
                Arguments.of(new Range(10L, 20L), -15L, new Range(-5L, 5L)));
    }

    private static Stream<Arguments> provideReflect() {
        return Stream.of(
                Arguments.of(new Range(20L, 30L), 100L, new Range(70L, 80L)),
                Arguments.of(new Range(-10L, 5L), 0L, new Range(-5L, 10L)));
    }

    private static Stream<Arguments> provideIntersect() {
        return Stream.of(
                Arguments.of(new Range(3L, 5L), new Range(6L, 8L), Optional.empty()),
                Arguments.of(new Range(3L, 5L), new Range(5L, 8L), Optional.of(Range.of(5L))),
                Arguments.of(
                        new Range(10L, 14L), new Range(12L, 18L), Optional.of(new Range(12L, 14L))),
                Arguments.of(
                        new Range(10L, 20L),
                        new Range(12L, 18L),
                        Optional.of(new Range(12L, 18L))));
    }

    private static Stream<Arguments> provideAtMost() {
        return Stream.of(
                Arguments.of(new Range(10L, 20L), 15L, Optional.of(new Range(10L, 15L))),
                Arguments.of(new Range(10L, 20L), 25L, Optional.of(new Range(10L, 20L))),
                Arguments.of(new Range(10L, 20L), 10L, Optional.of(Range.of(10L))),
                Arguments.of(new Range(10L, 20L), 9L, Optional.empty()));
    }

    private static Stream<Arguments> provideAtLeast() {
        return Stream.of(
                Arguments.of(new Range(10L, 20L), 15L, Optional.of(new Range(15L, 20L))),
                Arguments.of(new Range(10L, 20L), 5L, Optional.of(new Range(10L, 20L))),
                Arguments.of(new Range(10L, 20L), 20L, Optional.of(Range.of(20L))),
                Arguments.of(new Range(10L, 20L), 21L, Optional.empty()));
    }

    private static Stream<Arguments> provideTouches() {
        return Stream.of(
                Arguments.of(new Range(10L, 15L), new Range(13L, 20L), true),
                Arguments.of(new Range(10L, 15L), new Range(16L, 20L), true),
                Arguments.of(new Range(10L, 15L), new Range(17L, 20L), false),
                Arguments.of(Range.of(Long.MIN_VALUE), Range.of(Long.MAX_VALUE), false),
                Arguments.of(Range.of(Long.MIN_VALUE), Range.of(Long.MIN_VALUE), true),
                Arguments.of(
                        Range.of(Long.MAX_VALUE),
                        new Range(Long.MAX_VALUE - 2L, Long.MAX_VALUE - 1L),
                        true));
    }

    private static Stream<Arguments> provideMerge() {
        return Stream.of(
                Arguments.of(new Range(16L, 20L), new Range(12L, 18L), new Range(12L, 20L)),
                Arguments.of(new Range(10L, 15L), new Range(16L, 20L), new Range(10L, 20L)),
                Arguments.of(new Range(10L, 25L), new Range(12L, 18L), new Range(10L, 25L)));
    }

    private static Stream<Arguments> provideCompareTo() {
        return Stream.of(
                Arguments.of(new Range(5L, 10L), new Range(10L, 15L), -1),
                Arguments.of(new Range(10L, 15L), new Range(5L, 10L), 1),
                Arguments.of(new Range(10L, 12L), new Range(10L, 15L), -1),
                Arguments.of(new Range(10L, 15L), new Range(10L, 12L), 1),
                Arguments.of(new Range(10L, 15L), new Range(10L, 15L), 0));
    }
}
