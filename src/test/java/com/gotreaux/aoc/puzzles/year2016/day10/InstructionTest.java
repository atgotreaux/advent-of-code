package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> Instruction.of("value 5 goes to bot 2"));
    }

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Instruction expected) {
        assertEquals(expected, Instruction.of(line));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        "bot 2 gives low to bot 1 and high to bot 0",
                        new Instruction(
                                2,
                                new Destination(DestinationType.BOT, 1),
                                new Destination(DestinationType.BOT, 0))),
                Arguments.of(
                        "bot 1 gives low to output 1 and high to bot 0",
                        new Instruction(
                                1,
                                new Destination(DestinationType.OUTPUT, 1),
                                new Destination(DestinationType.BOT, 0))),
                Arguments.of(
                        "bot 0 gives low to output 2 and high to output 0",
                        new Instruction(
                                0,
                                new Destination(DestinationType.OUTPUT, 2),
                                new Destination(DestinationType.OUTPUT, 0))));
    }
}
