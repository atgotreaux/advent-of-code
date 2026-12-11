package com.gotreaux.aoc.utils.matrix;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DirectionTest {

    @ParameterizedTest
    @MethodSource("provideOpposite")
    void opposite(Direction direction, Direction expected) {
        assertEquals(expected, direction.opposite());
    }

    private static Stream<Arguments> provideOpposite() {
        return Stream.of(
                Arguments.of(Direction.NORTH, Direction.SOUTH),
                Arguments.of(Direction.SOUTH, Direction.NORTH),
                Arguments.of(Direction.EAST, Direction.WEST),
                Arguments.of(Direction.WEST, Direction.EAST),
                Arguments.of(Direction.SOUTHEAST, Direction.NORTHWEST),
                Arguments.of(Direction.SOUTHWEST, Direction.NORTHEAST),
                Arguments.of(Direction.NORTHEAST, Direction.SOUTHWEST),
                Arguments.of(Direction.NORTHWEST, Direction.SOUTHEAST));
    }
}
