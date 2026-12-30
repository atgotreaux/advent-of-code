package com.gotreaux.aoc.utils.cartesian;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;
import java.util.HashSet;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class PointTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String coordinates, Point expected) {
        assertEquals(expected, Point.of(coordinates));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "123", "123,456,789", "abc,def"})
    void throwsIfInvalidFormat(String coordinates) {
        assertThrows(IllegalArgumentException.class, () -> Point.of(coordinates));
    }

    @RepeatedTest(5)
    void translate() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var dx = generator.nextInt(-1000, 1000);
        var dy = generator.nextInt(-1000, 1000);

        assertEquals(new Point(point.x() + dx, point.y() + dy), point.translate(dx, dy));
    }

    @RepeatedTest(5)
    void moveUp() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x(), point.y() + units), point.move(RelativeDirection.UP, units));
    }

    @RepeatedTest(5)
    void moveDown() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x(), point.y() - units), point.move(RelativeDirection.DOWN, units));
    }

    @RepeatedTest(5)
    void moveLeft() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x() - units, point.y()), point.move(RelativeDirection.LEFT, units));
    }

    @RepeatedTest(5)
    void moveRight() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x() + units, point.y()),
                point.move(RelativeDirection.RIGHT, units));
    }

    @RepeatedTest(5)
    void moveNorth() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x(), point.y() + units),
                point.move(CardinalDirection.NORTH, units));
    }

    @RepeatedTest(5)
    void moveSouth() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x(), point.y() - units),
                point.move(CardinalDirection.SOUTH, units));
    }

    @RepeatedTest(5)
    void moveEast() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x() + units, point.y()), point.move(CardinalDirection.EAST, units));
    }

    @RepeatedTest(5)
    void moveWest() {
        var generator = RandomGenerator.getDefault();

        var point = new Point(generator.nextInt(-1000, 1000), generator.nextInt(-1000, 1000));

        var units = generator.nextInt(1, 1000);

        assertEquals(
                new Point(point.x() - units, point.y()), point.move(CardinalDirection.WEST, units));
    }

    @ParameterizedTest
    @MethodSource("provideManhattanDistance")
    void manhattanDistance(Point point, Point other, int expected) {
        assertEquals(expected, point.manhattanDistance(other));
    }

    @RepeatedTest(5)
    void hashCodeMatchesEquals() {
        var generator = RandomGenerator.getDefault();
        var x = generator.nextInt(-1000, 1000);
        var y = generator.nextInt(-1000, 1000);

        var first = new Point(x, y);
        var second = new Point(x, y);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void distinctHashCodesOnDenseGrid() {
        var min = -200;
        var max = 200;
        var side = max - min + 1;
        Collection<Integer> hashes = new HashSet<>(side * side);

        for (var x = min; x <= max; x++) {
            for (var y = min; y <= max; y++) {
                hashes.add(new Point(x, y).hashCode());
            }
        }

        assertEquals(side * side, hashes.size());
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("123,456", new Point(123, 456)),
                Arguments.of("-2,+8", new Point(-2, 8)),
                Arguments.of("+0,-0", Point.ORIGIN));
    }

    private static Stream<Arguments> provideManhattanDistance() {
        return Stream.of(
                Arguments.of(new Point(3, 4), new Point(3, 4), 0),
                Arguments.of(new Point(1, 2), new Point(4, 7), 8),
                Arguments.of(new Point(1, 2), new Point(-3, -4), 10));
    }
}
