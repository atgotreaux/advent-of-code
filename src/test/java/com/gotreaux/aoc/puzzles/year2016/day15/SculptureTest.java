package com.gotreaux.aoc.puzzles.year2016.day15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SculptureTest {

    @ParameterizedTest
    @MethodSource("provideFirstCapsulePressTime")
    void firstCapsulePressTime(Sculpture sculpture, long expectedTime) {
        var actualTime = sculpture.firstCapsulePressTime();

        assertEquals(expectedTime, actualTime);
    }

    @Test
    void throwsIfUnsolvable() {
        var sculpture = new Sculpture(List.of(new Disc(2, 0), new Disc(2, 0)));

        assertThrows(IllegalArgumentException.class, sculpture::firstCapsulePressTime);
    }

    private static Stream<Arguments> provideFirstCapsulePressTime() {
        return Stream.of(
                Arguments.of(new Sculpture(List.of(new Disc(5, 4), new Disc(2, 1))), 5L),
                Arguments.of(new Sculpture(List.of(new Disc(5, 4), new Disc(2, 0))), 0L),
                Arguments.of(new Sculpture(List.of(new Disc(4, 2), new Disc(6, 3))), 1L));
    }
}
