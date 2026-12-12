package com.gotreaux.aoc.utils.graph;

import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.stream.StreamSupport;

public class AStar<T> {

    public static <T> AStar<T> ofUnweighted(
            Function<T, Iterable<T>> neighbors, ToLongFunction<T> heuristic) {
        return new AStar<>(
                from ->
                        StreamSupport.stream(neighbors.apply(from).spliterator(), false)
                                .map(to -> new WeightedEdge<>(from, to, 1))
                                .toList(),
                heuristic);
    }

    private final Function<T, Iterable<WeightedEdge<T>>> edges;
    private final ToLongFunction<T> heuristic;

    AStar(Function<T, Iterable<WeightedEdge<T>>> edges, ToLongFunction<T> heuristic) {
        this.edges = edges;
        this.heuristic = heuristic;
    }

    public long getDistance(T from, T to) {
        return getDistance(from, to::equals);
    }

    public long getDistance(T from, Predicate<T> predicate) {
        Queue<Node<T>> frontier = new PriorityQueue<>(Comparator.comparingLong(Node::estimate));
        Map<T, Long> distances = new HashMap<>();

        distances.put(from, 0L);
        frontier.add(new Node<>(from, 0L, heuristic.applyAsLong(from)));

        while (!frontier.isEmpty()) {
            var node = frontier.remove();
            if (node.distance() > distances.get(node.vertex())) {
                continue;
            }

            if (predicate.test(node.vertex())) {
                return node.distance();
            }

            for (var edge : edges.apply(node.vertex())) {
                var distance = node.distance() + edge.weight();
                if (distance < distances.getOrDefault(edge.to(), Long.MAX_VALUE)) {
                    distances.put(edge.to(), distance);
                    frontier.add(
                            new Node<>(
                                    edge.to(),
                                    distance,
                                    distance + heuristic.applyAsLong(edge.to())));
                }
            }
        }

        return -1L;
    }
}
