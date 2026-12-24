package com.gotreaux.aoc.puzzles.year2016.day13;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CubicleMazeTest {

    private static final int EXAMPLE_FAVORITE_NUMBER = 10;

    @Test
    void throwsIfNegativeFavoriteNumber() {
        assertThrows(IllegalArgumentException.class, () -> new CubicleMaze(-1));
    }

    @ParameterizedTest
    @MethodSource("provideNegativeCoordinates")
    void isOpenRejectsNegativeCoordinates(Point point) {
        var maze = new CubicleMaze(EXAMPLE_FAVORITE_NUMBER);

        assertFalse(maze.isOpen(point));
    }

    @ParameterizedTest
    @MethodSource("provideOpenNeighbors")
    void openNeighbors(Point point, Set<Point> expected) {
        var maze = new CubicleMaze(EXAMPLE_FAVORITE_NUMBER);

        assertEquals(expected, Set.copyOf(maze.openNeighbors(point)));
    }

    @ParameterizedTest
    @MethodSource("provideFewestSteps")
    void fewestSteps(Point start, Point target, int expected) {
        var maze = new CubicleMaze(EXAMPLE_FAVORITE_NUMBER);

        assertEquals(expected, maze.fewestSteps(start, target));
    }

    @Test
    void throwsIfNegativeMaxSteps() {
        var maze = new CubicleMaze(EXAMPLE_FAVORITE_NUMBER);

        assertThrows(
                IllegalArgumentException.class, () -> maze.reachableLocations(new Point(1, 1), -1));
    }

    @ParameterizedTest
    @MethodSource("provideReachableLocations")
    void reachableLocations(Point start, int maxSteps, int expected) {
        var maze = new CubicleMaze(EXAMPLE_FAVORITE_NUMBER);

        assertEquals(expected, maze.reachableLocations(start, maxSteps));
    }

    private static Stream<Arguments> provideNegativeCoordinates() {
        return Stream.of(
                Arguments.of(new Point(-1, 0)),
                Arguments.of(new Point(0, -1)),
                Arguments.of(new Point(-1, -1)));
    }

    private static Stream<Arguments> provideOpenNeighbors() {
        return Stream.of(
                Arguments.of(new Point(0, 0), Set.of(new Point(0, 1))),
                Arguments.of(new Point(1, 1), Set.of(new Point(0, 1), new Point(1, 2))),
                Arguments.of(new Point(2, 2), Set.of(new Point(1, 2), new Point(3, 2))));
    }

    private static Stream<Arguments> provideFewestSteps() {
        return Stream.of(
                Arguments.of(new Point(1, 1), new Point(7, 4), 11),
                Arguments.of(new Point(1, 1), new Point(1, 1), 0),
                Arguments.of(new Point(1, 0), new Point(7, 4), -1),
                Arguments.of(new Point(1, 1), new Point(1, 0), -1),
                Arguments.of(new Point(-1, 0), new Point(7, 4), -1),
                Arguments.of(new Point(1, 1), new Point(0, -1), -1));
    }

    private static Stream<Arguments> provideReachableLocations() {
        return Stream.of(
                Arguments.of(new Point(1, 1), 0, 1),
                Arguments.of(new Point(1, 1), 1, 3),
                Arguments.of(new Point(1, 1), 2, 5),
                Arguments.of(new Point(1, 1), 3, 6),
                Arguments.of(new Point(1, 1), 4, 9),
                Arguments.of(new Point(1, 0), 5, 0),
                Arguments.of(new Point(-1, 0), 5, 0));
    }
}
