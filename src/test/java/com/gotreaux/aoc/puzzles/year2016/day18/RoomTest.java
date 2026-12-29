package com.gotreaux.aoc.puzzles.year2016.day18;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RoomTest {

    @ParameterizedTest
    @MethodSource("provideSafeTiles")
    void safeTiles(String firstRow, int rows, long expected) {
        var room = new Room(Row.of(firstRow));

        assertEquals(expected, room.safeTiles(rows));
    }

    private static Stream<Arguments> provideSafeTiles() {
        return Stream.of(Arguments.of("..^^.", 3, 6L), Arguments.of(".^^.^.^^^^", 10, 38L));
    }
}
