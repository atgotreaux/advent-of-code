package com.gotreaux.aoc.puzzles.year2026.day6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class OrientationTest {

    @ParameterizedTest
    @MethodSource("provideApply")
    void apply(Orientation orientation, Point point, Point expected) {
        assertEquals(expected, orientation.apply(point));
    }

    private static Stream<Arguments> provideApply() {
        var point = new Point(2, 5);
        return Stream.of(
                Arguments.of(Orientation.IDENTITY, point, new Point(2, 5)),
                Arguments.of(Orientation.ROTATE_90, point, new Point(5, -2)),
                Arguments.of(Orientation.ROTATE_180, point, new Point(-2, -5)),
                Arguments.of(Orientation.ROTATE_270, point, new Point(-5, 2)),
                Arguments.of(Orientation.FLIP_HORIZONTAL, point, new Point(-2, 5)),
                Arguments.of(Orientation.FLIP_VERTICAL, point, new Point(2, -5)),
                Arguments.of(Orientation.TRANSPOSE, point, new Point(5, 2)),
                Arguments.of(Orientation.ANTI_TRANSPOSE, point, new Point(-5, -2)));
    }
}
