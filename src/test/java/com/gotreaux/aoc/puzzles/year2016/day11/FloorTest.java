package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FloorTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Floor expected) {
        assertEquals(expected, Floor.of(line));
    }

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> Floor.of("Invalid floor description"));
    }

    @Test
    void merge() {
        var first = new Floor(Level.FIRST, Set.of("hydrogen"), Set.of("lithium"));
        var unlisted =
                new Floor(
                        Level.FIRST,
                        Set.of("elerium", "dilithium"),
                        Set.of("elerium", "dilithium"));

        var expected =
                new Floor(
                        Level.FIRST,
                        Set.of("hydrogen", "elerium", "dilithium"),
                        Set.of("lithium", "elerium", "dilithium"));

        assertEquals(expected, first.merge(unlisted));
    }

    @Test
    void throwsIfMergingDifferentLevels() {
        var first = new Floor(Level.FIRST, Set.of(), Set.of());
        var second = new Floor(Level.SECOND, Set.of(), Set.of());

        assertThrows(IllegalArgumentException.class, () -> first.merge(second));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        "The first floor contains a hydrogen-compatible microchip and a lithium-compatible microchip.",
                        new Floor(Level.FIRST, Set.of(), Set.of("hydrogen", "lithium"))),
                Arguments.of(
                        "The second floor contains a hydrogen generator.",
                        new Floor(Level.SECOND, Set.of("hydrogen"), Set.of())),
                Arguments.of(
                        "The third floor contains a lithium generator.",
                        new Floor(Level.THIRD, Set.of("lithium"), Set.of())),
                Arguments.of(
                        "The fourth floor contains nothing relevant.",
                        new Floor(Level.FOURTH, Set.of(), Set.of())));
    }
}
