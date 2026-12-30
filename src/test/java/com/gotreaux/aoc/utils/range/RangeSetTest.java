package com.gotreaux.aoc.utils.range;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RangeSetTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(Collection<Range> raw, List<Range> expectedRanges, long expectedSize) {
        var set = RangeSet.of(raw);

        assertEquals(expectedRanges, set.ranges());
        assertEquals(expectedSize, set.size());
    }

    @Test
    void flatMapMergesMappedRanges() {
        var set = RangeSet.of(10L);

        var mapped = set.flatMap(range -> List.of(range.shift(-1L), range.shift(0L)));

        assertEquals(List.of(new Range(9L, 10L)), mapped.ranges());
    }

    @Test
    void ofRange() {
        var range = new Range(3L, 5L);

        assertEquals(List.of(range), RangeSet.of(range).ranges());
    }

    @Test
    void min() {
        var set = new RangeSet(List.of(new Range(10L, 14L), new Range(3L, 5L)));

        assertEquals(3L, set.min());
    }

    @Test
    void throwsIfMinOfEmptySet() {
        var set = new RangeSet(List.of());

        assertThrows(NoSuchElementException.class, set::min);
    }

    @Test
    void constructorMergesRanges() {
        var set = new RangeSet(List.of(new Range(3L, 5L), new Range(0L, 2L)));

        assertEquals(List.of(new Range(0L, 5L)), set.ranges());
    }

    @ParameterizedTest
    @MethodSource("provideContains")
    void contains(long value, boolean expected) {
        var set = new RangeSet(List.of(new Range(3L, 5L), new Range(10L, 14L)));

        assertEquals(expected, set.contains(value));
    }

    @ParameterizedTest
    @MethodSource("provideComplement")
    void complement(List<Range> ranges, Range bounds, List<Range> expected) {
        assertEquals(expected, new RangeSet(ranges).complement(bounds).ranges());
    }

    private static Stream<Arguments> provideContains() {
        return Stream.of(
                Arguments.of(2L, false),
                Arguments.of(3L, true),
                Arguments.of(7L, false),
                Arguments.of(14L, true),
                Arguments.of(15L, false));
    }

    private static Stream<Arguments> provideComplement() {
        var bounds = new Range(0L, 9L);
        return Stream.of(
                Arguments.of(List.of(), bounds, List.of(bounds)),
                Arguments.of(List.of(bounds), bounds, List.of()),
                Arguments.of(List.of(new Range(-5L, 20L)), bounds, List.of()),
                Arguments.of(List.of(new Range(2L, 9L)), bounds, List.of(new Range(0L, 1L))),
                Arguments.of(List.of(new Range(0L, 7L)), bounds, List.of(new Range(8L, 9L))),
                Arguments.of(
                        List.of(new Range(5L, 8L), new Range(0L, 2L), new Range(4L, 7L)),
                        bounds,
                        List.of(Range.of(3L), Range.of(9L))),
                Arguments.of(
                        List.of(new Range(-5L, -2L), new Range(12L, 15L)), bounds, List.of(bounds)),
                Arguments.of(
                        List.of(new Range(0L, Long.MAX_VALUE)),
                        new Range(Long.MIN_VALUE, Long.MAX_VALUE),
                        List.of(new Range(Long.MIN_VALUE, -1L))));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(List.of(), List.of(), 0L),
                Arguments.of(
                        List.of(new Range(10L, 14L), new Range(12L, 18L)),
                        List.of(new Range(10L, 18L)),
                        9L),
                Arguments.of(
                        List.of(new Range(10L, 14L), new Range(15L, 18L)),
                        List.of(new Range(10L, 18L)),
                        9L),
                Arguments.of(
                        List.of(new Range(20L, 25L), new Range(5L, 10L), new Range(11L, 15L)),
                        List.of(new Range(5L, 15L), new Range(20L, 25L)),
                        17L),
                Arguments.of(
                        List.of(
                                new Range(3L, 5L),
                                new Range(10L, 14L),
                                new Range(16L, 20L),
                                new Range(12L, 18L)),
                        List.of(new Range(3L, 5L), new Range(10L, 20L)),
                        14L),
                Arguments.of(
                        List.of(new Range(10L, 30L), new Range(15L, 20L)),
                        List.of(new Range(10L, 30L)),
                        21L));
    }
}
