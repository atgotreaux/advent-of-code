package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IntervalSetTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(Collection<Interval> raw, List<Interval> expectedIntervals, long expectedSize) {
        var set = IntervalSet.of(raw.stream());

        assertEquals(expectedIntervals, set.intervals());
        assertEquals(expectedSize, set.size());
    }

    @Test
    void flatMapMergesMappedIntervals() {
        var set = IntervalSet.of(10L);

        var mapped = set.flatMap(interval -> Stream.of(interval.shift(-1L), interval.shift(0L)));

        assertEquals(List.of(new Interval(9L, 10L)), mapped.intervals());
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(List.of(), List.of(), 0L),
                Arguments.of(
                        List.of(new Interval(10L, 14L), new Interval(12L, 18L)),
                        List.of(new Interval(10L, 18L)),
                        9L),
                Arguments.of(
                        List.of(new Interval(10L, 14L), new Interval(15L, 18L)),
                        List.of(new Interval(10L, 18L)),
                        9L),
                Arguments.of(
                        List.of(
                                new Interval(20L, 25L),
                                new Interval(5L, 10L),
                                new Interval(11L, 15L)),
                        List.of(new Interval(5L, 15L), new Interval(20L, 25L)),
                        17L),
                Arguments.of(
                        List.of(new Interval(10L, 30L), new Interval(15L, 20L)),
                        List.of(new Interval(10L, 30L)),
                        21L));
    }
}
