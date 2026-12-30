package com.gotreaux.aoc.puzzles.year2023.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AlmanacMapTest {

    private static final List<String> GROUP = List.of("seed-to-soil map:", "100 10 5", "50 20 5");

    @Test
    void of() {
        var expected =
                new AlmanacMap(
                        List.of(
                                new AlmanacRange(new Range(10L, 14L), 90L),
                                new AlmanacRange(new Range(20L, 24L), 30L)));

        assertEquals(expected, AlmanacMap.of(GROUP));
    }

    @ParameterizedTest
    @MethodSource("provideDestinationsOf")
    void destinationsOf(Range sources, List<Range> expected) {
        var map = AlmanacMap.of(GROUP);

        assertEquals(expected, map.destinationsOf(RangeSet.of(sources)).ranges());
    }

    private static Stream<Arguments> provideDestinationsOf() {
        return Stream.of(
                Arguments.of(new Range(5L, 8L), List.of(new Range(5L, 8L))),
                Arguments.of(new Range(11L, 12L), List.of(new Range(101L, 102L))),
                Arguments.of(
                        new Range(8L, 16L),
                        List.of(new Range(8L, 9L), new Range(15L, 16L), new Range(100L, 104L))),
                Arguments.of(
                        new Range(13L, 21L),
                        List.of(new Range(15L, 19L), new Range(50L, 51L), new Range(103L, 104L))));
    }
}
