package com.gotreaux.aoc.utils.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AStarTest {

    @Test
    void getUnweightedDistance() {
        var graph = new Graph<String>();

        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("A", "E");
        graph.addDirectedEdge("B", "C");
        graph.addDirectedEdge("C", "D");
        graph.addDirectedEdge("E", "D");

        var aStar = AStar.ofUnweighted(graph::getNeighbors, _ -> 0L);

        assertEquals(2L, aStar.getDistance("A", "D"));
    }

    @Test
    void getDistanceToSelf() {
        var aStar = AStar.<Integer>ofUnweighted(i -> List.of(i + 1), _ -> 0L);

        assertEquals(0L, aStar.getDistance(3, 3));
    }

    @Test
    void getDistanceNotFound() {
        var graph = new Graph<String>();
        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("C", "D");

        var aStar = AStar.ofUnweighted(graph::getNeighbors, _ -> 0L);

        assertEquals(-1L, aStar.getDistance("A", "C"));
    }

    @Test
    void getDistanceWithHeuristic() {
        var aStar = AStar.<Integer>ofUnweighted(i -> List.of(i - 1, i + 1), i -> Math.abs(10 - i));

        assertEquals(7L, aStar.getDistance(3, 10));
        assertEquals(13L, aStar.getDistance(-3, 10));
    }

    @Test
    void getDistanceToGoal() {
        var aStar = AStar.<Integer>ofUnweighted(i -> List.of(i + 1, i * 2), _ -> 0L);

        assertEquals(4L, aStar.getDistance(1, i -> i >= 10));
    }

    @Test
    void getDistanceCheaperPath() {
        Map<String, List<WeightedEdge<String>>> edges =
                Map.of(
                        "A",
                        List.of(
                                new WeightedEdge<>("A", "D", 10L),
                                new WeightedEdge<>("A", "B", 1L)),
                        "B",
                        List.of(new WeightedEdge<>("B", "C", 2L)),
                        "C",
                        List.of(new WeightedEdge<>("C", "D", 3L)),
                        "D",
                        List.of());

        var aStar = new AStar<>(edges::get, _ -> 0L);

        assertEquals(6L, aStar.getDistance("A", "D"));
    }
}
