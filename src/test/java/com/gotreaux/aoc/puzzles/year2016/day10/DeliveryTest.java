package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DeliveryTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Delivery.of("bot 2 gives low to bot 1 and high to bot 0"));
    }

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Delivery expected) {
        assertEquals(expected, Delivery.of(line));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        "value 5 goes to bot 2",
                        new Delivery(new Destination(DestinationType.BOT, 2), 5)),
                Arguments.of(
                        "value 3 goes to bot 1",
                        new Delivery(new Destination(DestinationType.BOT, 1), 3)),
                Arguments.of(
                        "value 2 goes to bot 2",
                        new Delivery(new Destination(DestinationType.BOT, 2), 2)));
    }
}
