package com.gotreaux.aoc.puzzles.year2026.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TileTest {

    @ParameterizedTest
    @MethodSource("provideIsPassable")
    void isPassible(Tile tile, boolean expected) {
        assertEquals(expected, tile.isOpen());
    }

    private static Stream<Arguments> provideIsPassable() {
        return Stream.of(
                Arguments.of(Tile.PATH, true),
                Arguments.of(Tile.CRYSTAL, false),
                Arguments.of(Tile.ROBOT, true),
                Arguments.of(Tile.SHELTER, true));
    }
}
