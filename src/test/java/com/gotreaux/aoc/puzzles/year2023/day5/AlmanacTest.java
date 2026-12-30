package com.gotreaux.aoc.puzzles.year2023.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AlmanacTest {

    private static final Almanac EXAMPLE =
            Almanac.of(
                    List.of(
                            List.of("seed-to-soil map:", "50 98 2", "52 50 48"),
                            List.of("soil-to-fertilizer map:", "0 15 37", "37 52 2", "39 0 15"),
                            List.of(
                                    "fertilizer-to-water map:",
                                    "49 53 8",
                                    "0 11 42",
                                    "42 0 7",
                                    "57 7 4"),
                            List.of("water-to-light map:", "88 18 7", "18 25 70"),
                            List.of(
                                    "light-to-temperature map:",
                                    "45 77 23",
                                    "81 45 19",
                                    "68 64 13"),
                            List.of("temperature-to-humidity map:", "0 69 1", "1 0 69"),
                            List.of("humidity-to-location map:", "60 56 37", "56 93 4")));

    @ParameterizedTest
    @MethodSource("provideLocationsOfSeed")
    void locationsOfSeed(long seed, long expectedLocation) {
        assertEquals(RangeSet.of(expectedLocation), EXAMPLE.locationsOf(RangeSet.of(seed)));
    }

    @ParameterizedTest
    @MethodSource("provideLocationsOfSeedRange")
    void locationsOfSeedRange(Range seeds) {
        var expected =
                RangeSet.of(
                        seeds.stream()
                                .mapToObj(seed -> EXAMPLE.locationsOf(RangeSet.of(seed)))
                                .flatMap(locations -> locations.ranges().stream())
                                .toList());

        assertEquals(expected, EXAMPLE.locationsOf(RangeSet.of(seeds)));
    }

    private static Stream<Arguments> provideLocationsOfSeed() {
        return Stream.of(
                Arguments.of(79L, 82L),
                Arguments.of(14L, 43L),
                Arguments.of(55L, 86L),
                Arguments.of(13L, 35L));
    }

    private static Stream<Range> provideLocationsOfSeedRange() {
        return Stream.of(
                new Range(79L, 92L), new Range(55L, 67L), new Range(0L, 120L), Range.of(99L));
    }
}
