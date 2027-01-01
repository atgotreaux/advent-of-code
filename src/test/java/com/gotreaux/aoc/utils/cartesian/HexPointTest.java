package com.gotreaux.aoc.utils.cartesian;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HexPointTest {

    @ParameterizedTest
    @MethodSource("provideMove")
    void move(HexDirection direction, HexPoint expected) {
        var point = new HexPoint(2, 5);

        assertEquals(expected, point.move(direction));
    }

    @ParameterizedTest
    @MethodSource("provideDistance")
    void distance(HexPoint point, HexPoint other, int expected) {
        assertEquals(expected, point.distance(other));
    }

    private static Stream<Arguments> provideMove() {
        return Stream.of(
                Arguments.of(HexDirection.NORTH, new HexPoint(2, 4)),
                Arguments.of(HexDirection.SOUTH, new HexPoint(2, 6)),
                Arguments.of(HexDirection.NORTHEAST, new HexPoint(3, 4)),
                Arguments.of(HexDirection.NORTHWEST, new HexPoint(1, 5)),
                Arguments.of(HexDirection.SOUTHEAST, new HexPoint(3, 5)),
                Arguments.of(HexDirection.SOUTHWEST, new HexPoint(1, 6)));
    }

    private static Stream<Arguments> provideDistance() {
        return Stream.of(
                Arguments.of(new HexPoint(3, 4), new HexPoint(3, 4), 0),
                Arguments.of(new HexPoint(2, 3), new HexPoint(4, 2), 2),
                Arguments.of(new HexPoint(3, -1), HexPoint.ORIGIN, 3),
                Arguments.of(new HexPoint(-1, 3), HexPoint.ORIGIN, 3),
                Arguments.of(new HexPoint(1, 2), HexPoint.ORIGIN, 3));
    }
}
