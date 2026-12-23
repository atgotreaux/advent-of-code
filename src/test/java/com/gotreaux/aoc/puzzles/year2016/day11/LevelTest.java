package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LevelTest {

    @ParameterizedTest
    @MethodSource("provideAdjacent")
    void adjacent(Level level, List<Level> expected) {
        assertEquals(expected, level.adjacent());
    }

    private static Stream<Arguments> provideAdjacent() {
        return Stream.of(
                Arguments.of(Level.FIRST, List.of(Level.SECOND)),
                Arguments.of(Level.SECOND, List.of(Level.FIRST, Level.THIRD)),
                Arguments.of(Level.THIRD, List.of(Level.SECOND, Level.FOURTH)),
                Arguments.of(Level.FOURTH, List.of(Level.THIRD)));
    }
}
