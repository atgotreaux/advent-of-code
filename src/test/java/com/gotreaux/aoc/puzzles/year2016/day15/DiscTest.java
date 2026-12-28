package com.gotreaux.aoc.puzzles.year2016.day15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.math.Congruence;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class DiscTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Disc expected) {
        assertEquals(expected, Disc.of(line));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "Disc #1 has 5 positions; at time=0, it is at position 4",
                "Disc #1 has five positions; at time=0, it is at position 4.",
                ""
            })
    void throwsIfInvalidLine(CharSequence line) {
        assertThrows(IllegalArgumentException.class, () -> Disc.of(line));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -5})
    void throwsIfPositionsIsNonPositive(int positions) {
        assertThrows(IllegalArgumentException.class, () -> new Disc(positions, 0));
    }

    @ParameterizedTest
    @ValueSource(ints = {-4, -1, 5, 8})
    void throwsIfInvalidPosition(int startPosition) {
        assertThrows(IllegalArgumentException.class, () -> new Disc(5, startPosition));
    }

    @ParameterizedTest
    @MethodSource("provideAlignmentAtDepth")
    void alignmentAtDepth(Disc disc, int depth, Congruence expected) {
        assertEquals(expected, disc.alignmentAtDepth(depth));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        "Disc #1 has 5 positions; at time=0, it is at position 4.", new Disc(5, 4)),
                Arguments.of(
                        "Disc #2 has 2 positions; at time=0, it is at position 1.",
                        new Disc(2, 1)));
    }

    private static Stream<Arguments> provideAlignmentAtDepth() {
        return Stream.of(
                Arguments.of(new Disc(5, 4), 1, new Congruence(0L, 5L)),
                Arguments.of(new Disc(2, 1), 2, new Congruence(1L, 2L)));
    }
}
