package com.gotreaux.aoc.puzzles.year2026.day12;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RoomTest {

    @ParameterizedTest
    @ValueSource(strings = {"", "Room T:", "Room \"TT\":"})
    void throwsIfInvalidHeader(String header) {
        var sections = List.of(List.of(header));

        assertThrows(IllegalArgumentException.class, () -> Room.of(sections));
    }
}
