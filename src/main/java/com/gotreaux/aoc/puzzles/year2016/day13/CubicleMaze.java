package com.gotreaux.aoc.puzzles.year2016.day13;

import com.gotreaux.aoc.utils.cartesian.CardinalDirection;
import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.graph.BFS;
import java.util.Arrays;
import java.util.List;

record CubicleMaze(int favoriteNumber) {

    CubicleMaze {
        if (favoriteNumber < 0) {
            throw new IllegalArgumentException(
                    "Favorite number must be non-negative: " + favoriteNumber);
        }
    }

    boolean isOpen(Point point) {
        if (point.x() < 0 || point.y() < 0) {
            return false;
        }

        var x = Long.valueOf(point.x());
        var y = Long.valueOf(point.y());
        var sum = Math.addExact(x, y);
        var value = Math.multiplyExact(sum, sum) + Math.multiplyExact(x, 3L) + y + favoriteNumber;

        return Long.bitCount(value) % 2 == 0;
    }

    List<Point> openNeighbors(Point point) {
        return Arrays.stream(CardinalDirection.values())
                .map(direction -> point.move(direction, 1))
                .filter(this::isOpen)
                .toList();
    }

    int fewestSteps(Point start, Point target) {
        if (!isOpen(start) || !isOpen(target)) {
            return -1;
        }

        var bfs = new BFS<>(this::openNeighbors);

        return bfs.getDistance(start, target);
    }

    int reachableLocations(Point start, int maxSteps) {
        if (maxSteps < 0) {
            throw new IllegalArgumentException("Max steps must be non-negative: " + maxSteps);
        }
        if (!isOpen(start)) {
            return 0;
        }

        var distances = new BFS<>(this::openNeighbors).getDistances(start, maxSteps);

        return distances.size();
    }
}
