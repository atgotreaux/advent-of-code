package com.gotreaux.aoc.puzzles.year2026.day6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AlignmentTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(Orientation orientation, Point source, Point target, Alignment expected) {
        assertEquals(expected, Alignment.of(orientation, source, target));
    }

    @ParameterizedTest
    @MethodSource("provideApply")
    void apply(Alignment alignment, Point point, Point expected) {
        assertEquals(expected, alignment.apply(point));
    }

    private static Stream<Arguments> provideOf() {
        var source = new Point(1, 0);
        var target = new Point(11, 20);
        return Stream.of(
                Arguments.of(
                        Orientation.IDENTITY,
                        source,
                        target,
                        new Alignment(Orientation.IDENTITY, 10, 20)),
                Arguments.of(
                        Orientation.ROTATE_90,
                        source,
                        target,
                        new Alignment(Orientation.ROTATE_90, 11, 21)),
                Arguments.of(
                        Orientation.TRANSPOSE,
                        source,
                        target,
                        new Alignment(Orientation.TRANSPOSE, 11, 19)));
    }

    private static Stream<Arguments> provideApply() {
        return Stream.of(
                Arguments.of(
                        new Alignment(Orientation.IDENTITY, 10, 20),
                        new Point(2, 2),
                        new Point(12, 22)),
                Arguments.of(
                        new Alignment(Orientation.ROTATE_90, 11, 21),
                        new Point(2, 2),
                        new Point(13, 19)),
                Arguments.of(
                        new Alignment(Orientation.TRANSPOSE, 11, 19),
                        new Point(2, 2),
                        new Point(13, 21)));
    }
}
