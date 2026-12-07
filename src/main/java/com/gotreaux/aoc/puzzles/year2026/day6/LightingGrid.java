package com.gotreaux.aoc.puzzles.year2026.day6;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.graph.BFS;
import com.gotreaux.aoc.utils.graph.Graph;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

record LightingGrid(Map<Integer, Point> positions) {

    private static final int CORNER_DEGREE = 2;

    LightingGrid {
        if (positions.isEmpty()) {
            throw new IllegalArgumentException("Lighting grid cannot be empty");
        }
    }

    static LightingGrid of(Iterable<Light> lights) {
        var graph = new Graph<Integer>();
        lights.forEach(light ->
                light.connections()
                        .forEach(connection -> graph.addUndirectedEdge(light.id(), connection)));

        var corners =
                graph.getVertices().stream()
                        .filter(vertex -> graph.getNeighbors(vertex).size() == CORNER_DEGREE)
                        .toList();

        var bfs = new BFS<>(graph);
        var origin = corners.getFirst();
        var originDistances = bfs.getDistances(origin);

        var adjacent =
                corners.stream()
                        .skip(1)
                        .min(Comparator.comparingInt(originDistances::get))
                        .orElseThrow();
        var edgeLength = originDistances.get(adjacent);
        var adjacentDistances = bfs.getDistances(adjacent);

        var positions =
                graph.getVertices().stream()
                        .collect(
                                Collectors.toUnmodifiableMap(
                                        Function.identity(),
                                        id -> {
                                            var distOrigin = originDistances.get(id);
                                            var distAdjacent = adjacentDistances.get(id);
                                            var x = (distOrigin + distAdjacent - edgeLength) / 2;
                                            var y = (distOrigin - distAdjacent + edgeLength) / 2;
                                            return new Point(x, y);
                                        }));

        return new LightingGrid(positions);
    }

    boolean containsLight(int lightId) {
        return positions.containsKey(lightId);
    }

    Point getPosition(int lightId) {
        return Optional.ofNullable(positions.get(lightId))
                .orElseThrow(() -> new IllegalArgumentException("Unknown light ID: " + lightId));
    }

    int getMiddleLightId() {
        var xStats = positions.values().stream().mapToInt(Point::x).summaryStatistics();
        var yStats = positions.values().stream().mapToInt(Point::y).summaryStatistics();
        var center =
                new Point(
                        (xStats.getMin() + xStats.getMax()) / 2,
                        (yStats.getMin() + yStats.getMax()) / 2);

        return positions.entrySet().stream()
                .filter(entry -> entry.getValue().equals(center))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow();
    }

    LightingGrid orient(Map<Integer, Point> anchors) {
        if (anchors.isEmpty()) {
            throw new IllegalArgumentException("Anchors cannot be empty");
        }

        var firstAnchor = anchors.entrySet().iterator().next();
        var sourceAnchor = positions.get(firstAnchor.getKey());
        var targetAnchor = firstAnchor.getValue();

        var alignment =
                Arrays.stream(Orientation.values())
                        .map(orientation -> Alignment.of(orientation, sourceAnchor, targetAnchor))
                        .filter(candidate -> matches(candidate, anchors))
                        .findFirst()
                        .orElseThrow();

        var orientedPositions =
                positions.entrySet().stream()
                        .collect(
                                Collectors.toUnmodifiableMap(
                                        Map.Entry::getKey,
                                        entry -> alignment.apply(entry.getValue())));

        return new LightingGrid(orientedPositions);
    }

    private boolean matches(Alignment alignment, Map<Integer, Point> anchors) {
        return anchors.entrySet().stream()
                .allMatch(entry ->
                        alignment.apply(positions.get(entry.getKey())).equals(entry.getValue()));
    }
}
