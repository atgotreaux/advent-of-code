package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IntervalTest {

    @Test
    void throwsIfStartIsGreaterThanEnd() {
        assertThrows(IllegalArgumentException.class, () -> new Interval(10L, 5L));
    }

    @Test
    void ofSingleton() {
        assertEquals(new Interval(42L, 42L), Interval.of(42L));
    }

    @ParameterizedTest
    @MethodSource("provideSize")
    void size(Interval interval, long expected) {
        assertEquals(expected, interval.size());
    }

    @ParameterizedTest
    @MethodSource("provideShift")
    void shift(Interval interval, long offset, Interval expected) {
        assertEquals(expected, interval.shift(offset));
    }

    @ParameterizedTest
    @MethodSource("provideReflect")
    void reflect(Interval interval, long pivot, Interval expected) {
        assertEquals(expected, interval.reflect(pivot));
    }

    @ParameterizedTest
    @MethodSource("provideAtMost")
    void atMost(Interval interval, long max, Optional<Interval> expected) {
        assertEquals(expected, interval.atMost(max));
    }

    @ParameterizedTest
    @MethodSource("provideAtLeast")
    void atLeast(Interval interval, long min, Optional<Interval> expected) {
        assertEquals(expected, interval.atLeast(min));
    }

    @ParameterizedTest
    @MethodSource("provideTouches")
    void touches(Interval first, Interval second, boolean expected) {
        assertEquals(expected, first.touches(second));
    }

    @ParameterizedTest
    @MethodSource("provideMerge")
    void merge(Interval first, Interval second, Interval expected) {
        assertEquals(expected, first.merge(second));
    }

    @ParameterizedTest
    @MethodSource("provideCompareTo")
    void compareTo(Comparable<Interval> first, Interval second, int expectedSignum) {
        assertEquals(expectedSignum, Integer.signum(first.compareTo(second)));
    }

    private static Stream<Arguments> provideSize() {
        return Stream.of(
                Arguments.of(Interval.of(7L), 1L),
                Arguments.of(new Interval(3L, 5L), 3L),
                Arguments.of(new Interval(-5L, 5L), 11L));
    }

    private static Stream<Arguments> provideShift() {
        return Stream.of(
                Arguments.of(new Interval(10L, 20L), 5L, new Interval(15L, 25L)),
                Arguments.of(new Interval(10L, 20L), -15L, new Interval(-5L, 5L)));
    }

    private static Stream<Arguments> provideReflect() {
        return Stream.of(
                Arguments.of(new Interval(20L, 30L), 100L, new Interval(70L, 80L)),
                Arguments.of(new Interval(-10L, 5L), 0L, new Interval(-5L, 10L)));
    }

    private static Stream<Arguments> provideAtMost() {
        return Stream.of(
                Arguments.of(new Interval(10L, 20L), 15L, Optional.of(new Interval(10L, 15L))),
                Arguments.of(new Interval(10L, 20L), 25L, Optional.of(new Interval(10L, 20L))),
                Arguments.of(new Interval(10L, 20L), 10L, Optional.of(Interval.of(10L))),
                Arguments.of(new Interval(10L, 20L), 9L, Optional.empty()));
    }

    private static Stream<Arguments> provideAtLeast() {
        return Stream.of(
                Arguments.of(new Interval(10L, 20L), 15L, Optional.of(new Interval(15L, 20L))),
                Arguments.of(new Interval(10L, 20L), 5L, Optional.of(new Interval(10L, 20L))),
                Arguments.of(new Interval(10L, 20L), 20L, Optional.of(Interval.of(20L))),
                Arguments.of(new Interval(10L, 20L), 21L, Optional.empty()));
    }

    private static Stream<Arguments> provideTouches() {
        return Stream.of(
                Arguments.of(new Interval(10L, 15L), new Interval(13L, 20L), true),
                Arguments.of(new Interval(10L, 15L), new Interval(16L, 20L), true),
                Arguments.of(new Interval(16L, 20L), new Interval(10L, 15L), true),
                Arguments.of(new Interval(10L, 15L), new Interval(17L, 20L), false),
                Arguments.of(new Interval(17L, 20L), new Interval(10L, 15L), false));
    }

    private static Stream<Arguments> provideMerge() {
        return Stream.of(
                Arguments.of(
                        new Interval(10L, 15L), new Interval(16L, 20L), new Interval(10L, 20L)),
                Arguments.of(
                        new Interval(10L, 25L), new Interval(12L, 18L), new Interval(10L, 25L)));
    }

    private static Stream<Arguments> provideCompareTo() {
        return Stream.of(
                Arguments.of(new Interval(5L, 10L), new Interval(10L, 15L), -1),
                Arguments.of(new Interval(10L, 15L), new Interval(5L, 10L), 1),
                Arguments.of(new Interval(10L, 12L), new Interval(10L, 15L), -1),
                Arguments.of(new Interval(10L, 15L), new Interval(10L, 12L), 1),
                Arguments.of(new Interval(10L, 15L), new Interval(10L, 15L), 0));
    }
}
