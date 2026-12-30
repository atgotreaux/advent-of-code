package com.gotreaux.aoc.puzzles.year2023.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.range.Range;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class AlmanacRangeTest {

    @Test
    void of() {
        assertEquals(new AlmanacRange(new Range(50L, 97L), 2L), AlmanacRange.of("52 50 48"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "52 50", "52 50 48 1", "52 50 0", "52 50 -1", "a b c"})
    void throwsIfInvalidLine(String line) {
        assertThrows(IllegalArgumentException.class, () -> AlmanacRange.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideShiftOverlap")
    void shiftOverlap(Range sources, Optional<Range> expected) {
        var range = AlmanacRange.of("100 10 5");

        assertEquals(expected, range.shiftOverlap(sources));
    }

    private static Stream<Arguments> provideShiftOverlap() {
        return Stream.of(
                Arguments.of(Range.of(9L), Optional.empty()),
                Arguments.of(Range.of(10L), Optional.of(Range.of(100L))),
                Arguments.of(Range.of(14L), Optional.of(Range.of(104L))),
                Arguments.of(Range.of(15L), Optional.empty()),
                Arguments.of(new Range(8L, 12L), Optional.of(new Range(100L, 102L))),
                Arguments.of(new Range(8L, 20L), Optional.of(new Range(100L, 104L))));
    }
}
