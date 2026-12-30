package com.gotreaux.aoc.puzzles.year2016.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class StorageNodeTest {

    @Test
    void of() {
        var node = StorageNode.of("/dev/grid/node-x3-y14    90T   67T    23T   74%");

        assertEquals(new StorageNode(new Point(3, 14), 67, 23), node);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "Filesystem              Size  Used  Avail  Use%",
                "/dev/grid/node-x3    90T   67T    23T   74%",
                ""
            })
    void throwsIfInvalidLine(CharSequence line) {
        assertThrows(IllegalArgumentException.class, () -> StorageNode.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideIsEmpty")
    void isEmpty(StorageNode node, boolean expected) {
        assertEquals(expected, node.isEmpty());
    }

    @ParameterizedTest
    @MethodSource("provideIsViablePair")
    void isViablePair(StorageNode node, StorageNode other, boolean expected) {
        assertEquals(expected, node.isViablePair(other));
    }

    private static Stream<Arguments> provideIsEmpty() {
        return Stream.of(
                Arguments.of(new StorageNode(Point.ORIGIN, 0, 10), true),
                Arguments.of(new StorageNode(Point.ORIGIN, 10, 0), false));
    }

    private static Stream<Arguments> provideIsViablePair() {
        var node = new StorageNode(Point.ORIGIN, 5, 7);

        return Stream.of(
                Arguments.of(node, new StorageNode(new Point(3, 4), 2, 8), true),
                Arguments.of(node, new StorageNode(new Point(0, 1), 5, 5), true),
                Arguments.of(node, new StorageNode(new Point(0, 1), 6, 4), false),
                Arguments.of(new StorageNode(new Point(0, 1), 0, 10), node, false),
                Arguments.of(node, node, false),
                Arguments.of(node, new StorageNode(new Point(0, 1), 5, 7), true));
    }
}
