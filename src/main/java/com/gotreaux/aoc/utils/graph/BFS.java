package com.gotreaux.aoc.utils.graph;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public class BFS<T> {

    private final Function<T, Iterable<T>> neighbors;

    public BFS(Graph<T> graph) {
        this(graph::getNeighbors);
    }

    public BFS(Function<T, Iterable<T>> neighbors) {
        this.neighbors = neighbors;
    }

    public Map<T, Integer> getDistances(T from) {
        return search(List.of(from), null, Integer.MAX_VALUE);
    }

    public Map<T, Integer> getDistances(Iterable<T> origins) {
        return search(origins, null, Integer.MAX_VALUE);
    }

    public Map<T, Integer> getDistances(T from, int maxDepth) {
        if (maxDepth < 0) {
            throw new IllegalArgumentException("Max depth must be non-negative: " + maxDepth);
        }

        return search(List.of(from), null, maxDepth);
    }

    public int getDistance(T from, T to) {
        return search(List.of(from), to, Integer.MAX_VALUE).getOrDefault(to, -1);
    }

    private Map<T, Integer> search(Iterable<T> origins, @Nullable T to, int maxDepth) {
        Queue<T> queue = new ArrayDeque<>();
        Map<T, Integer> distances = new HashMap<>();

        for (var origin : origins) {
            if (distances.putIfAbsent(origin, 0) == null) {
                queue.add(origin);
            }
        }
        if (to != null && distances.containsKey(to)) {
            return distances;
        }

        while (!queue.isEmpty()) {
            var current = queue.remove();
            var currentDistance = distances.get(current);
            if (currentDistance == maxDepth) {
                continue;
            }

            for (var neighbor : neighbors.apply(current)) {
                if (distances.putIfAbsent(neighbor, currentDistance + 1) == null) {
                    if (neighbor.equals(to)) {
                        return distances;
                    }
                    queue.add(neighbor);
                }
            }
        }

        return distances;
    }
}
