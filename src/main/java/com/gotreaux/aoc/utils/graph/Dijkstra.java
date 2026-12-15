package com.gotreaux.aoc.utils.graph;

import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Function;
import java.util.function.Predicate;

public class Dijkstra<T> {

    private final Function<T, Iterable<WeightedEdge<T>>> edges;

    public Dijkstra(Function<T, Iterable<WeightedEdge<T>>> edges) {
        this.edges = edges;
    }

    public Map<T, Long> getDistances(T from) {
        return getDistances(List.of(from));
    }

    public Map<T, Long> getDistances(Iterable<T> origins) {
        return search(origins, _ -> false);
    }

    public long getDistance(T from, T to) {
        return getDistance(from, to::equals);
    }

    public long getDistance(T from, Predicate<T> predicate) {
        return search(List.of(from), predicate).entrySet().stream()
                .filter(settled -> predicate.test(settled.getKey()))
                .mapToLong(Map.Entry::getValue)
                .findAny()
                .orElse(-1L);
    }

    private Map<T, Long> search(Iterable<T> origins, Predicate<T> predicate) {
        Queue<Node<T>> frontier = new PriorityQueue<>(Comparator.comparingLong(Node::distance));
        Map<T, Long> tentative = new HashMap<>();
        Map<T, Long> settled = new HashMap<>();

        for (var origin : origins) {
            tentative.put(origin, 0L);
            frontier.add(new Node<>(origin, 0L, 0L));
        }

        while (!frontier.isEmpty()) {
            var node = frontier.remove();
            if (settled.putIfAbsent(node.vertex(), node.distance()) != null) {
                continue;
            }

            if (predicate.test(node.vertex())) {
                break;
            }

            for (var edge : edges.apply(node.vertex())) {
                if (edge.weight() < 0L) {
                    throw new IllegalArgumentException("Negative edge weight: " + edge);
                }

                var distance = node.distance() + edge.weight();
                if (distance < tentative.getOrDefault(edge.to(), Long.MAX_VALUE)) {
                    tentative.put(edge.to(), distance);
                    frontier.add(new Node<>(edge.to(), distance, distance));
                }
            }
        }

        return settled;
    }
}
