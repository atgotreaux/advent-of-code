package com.gotreaux.aoc.puzzles.year2016.day19;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class WhiteElephantPartyTest {

    @ParameterizedTest
    @MethodSource("provideWinnerStealingLeft")
    void winnerStealingLeft(long elves, long expected) {
        var party = new WhiteElephantParty(elves);

        assertEquals(expected, party.winnerStealingLeft());
    }

    @ParameterizedTest
    @MethodSource("provideWinnerStealingAcross")
    void winnerStealingAcross(long elves, long expected) {
        var party = new WhiteElephantParty(elves);

        assertEquals(expected, party.winnerStealingAcross());
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, -1L})
    void throwsIfNoElves(long elves) {
        assertThrows(IllegalArgumentException.class, () -> new WhiteElephantParty(elves));
    }

    private static Stream<Arguments> provideWinnerStealingLeft() {
        return Stream.of(
                Arguments.of(1L, 1L),
                Arguments.of(2L, 1L),
                Arguments.of(3L, 3L),
                Arguments.of(4L, 1L),
                Arguments.of(5L, 3L),
                Arguments.of(6L, 5L),
                Arguments.of(7L, 7L),
                Arguments.of(8L, 1L));
    }

    private static Stream<Arguments> provideWinnerStealingAcross() {
        return Stream.of(
                Arguments.of(1L, 1L),
                Arguments.of(2L, 1L),
                Arguments.of(3L, 3L),
                Arguments.of(4L, 1L),
                Arguments.of(5L, 2L),
                Arguments.of(6L, 3L),
                Arguments.of(7L, 5L),
                Arguments.of(8L, 7L),
                Arguments.of(9L, 9L),
                Arguments.of(10L, 1L));
    }
}
