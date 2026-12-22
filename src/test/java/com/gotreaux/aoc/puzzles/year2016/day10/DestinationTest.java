package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DestinationTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> Destination.of("bot 1 2"));
    }

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String input, Destination expected) {
        assertEquals(expected, Destination.of(input));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("bot 2", new Destination(DestinationType.BOT, 2)),
                Arguments.of("bot 0", new Destination(DestinationType.BOT, 0)),
                Arguments.of("output 1", new Destination(DestinationType.OUTPUT, 1)));
    }
}
