package com.gotreaux.aoc.puzzles.year2015.day25;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MachineTest {

    @ParameterizedTest
    @MethodSource("provideMessageAt")
    void messageAt(CodePosition position, long expected) {
        var machine =
                new Machine(
                        LetItSnowPuzzle.FIRST_CODE,
                        LetItSnowPuzzle.MULTIPLIER,
                        LetItSnowPuzzle.MODULUS);

        assertEquals(expected, machine.messageAt(position));
    }

    private static Stream<Arguments> provideMessageAt() {
        return Stream.of(
                Arguments.of(new CodePosition(1, 1), LetItSnowPuzzle.FIRST_CODE.longValue()),
                Arguments.of(new CodePosition(2, 1), 31916031L),
                Arguments.of(new CodePosition(1, 2), 18749137L),
                Arguments.of(new CodePosition(6, 6), 27995004L));
    }
}
