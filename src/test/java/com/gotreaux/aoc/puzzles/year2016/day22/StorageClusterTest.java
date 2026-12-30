package com.gotreaux.aoc.puzzles.year2016.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class StorageClusterTest {

    private static final int WIDTH = 3;

    @Test
    void numberOfViablePairs() {
        var cluster =
                new StorageCluster(
                        List.of(
                                new StorageNode(new Point(0, 0), 3, 7),
                                new StorageNode(new Point(0, 1), 5, 4),
                                new StorageNode(new Point(1, 0), 9, 1)));

        assertEquals(2L, cluster.numberOfViablePairs());
    }

    @ParameterizedTest
    @MethodSource("provideFewestStepsToAccessGoal")
    void fewestStepsToAccessGoal(StorageCluster cluster, long expected) {
        assertEquals(expected, cluster.fewestStepsToAccessGoal());
    }

    private static Stream<Arguments> provideFewestStepsToAccessGoal() {
        return Stream.of(
                Arguments.of(cluster(3, new Point(1, 2), Set.of(new Point(1, 1))), 12L),
                Arguments.of(
                        cluster(2, new Point(0, 1), Set.of(new Point(1, 0), new Point(1, 1))),
                        -1L));
    }

    private static StorageCluster cluster(int height, Point empty, Set<Point> immovable) {
        var nodes =
                IntStream.range(0, WIDTH)
                        .boxed()
                        .flatMap(x -> IntStream.range(0, height).mapToObj(y -> new Point(x, y)))
                        .map(location -> node(location, empty, immovable))
                        .toList();

        return new StorageCluster(nodes);
    }

    private static StorageNode node(Point location, Point empty, Set<Point> immovable) {
        if (location.equals(empty)) {
            return new StorageNode(location, 0, 10);
        }

        return immovable.contains(location)
                ? new StorageNode(location, 90, 5)
                : new StorageNode(location, 6, 4);
    }
}
