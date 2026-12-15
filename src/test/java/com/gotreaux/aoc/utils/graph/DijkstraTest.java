package com.gotreaux.aoc.utils.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DijkstraTest {

    private static final Map<String, List<WeightedEdge<String>>> EDGES =
            Map.of(
                    "A",
                    List.of(new WeightedEdge<>("A", "D", 10L), new WeightedEdge<>("A", "B", 1L)),
                    "B",
                    List.of(new WeightedEdge<>("B", "C", 2L)),
                    "C",
                    List.of(new WeightedEdge<>("C", "D", 3L)),
                    "D",
                    List.of(),
                    "E",
                    List.of(new WeightedEdge<>("E", "D", 1L)));

    @Test
    void getDistanceCheaperPath() {
        var dijkstra = new Dijkstra<>(EDGES::get);

        assertEquals(6L, dijkstra.getDistance("A", "D"));
    }

    @Test
    void getDistanceToSelf() {
        var dijkstra = new Dijkstra<Integer>(i -> List.of(new WeightedEdge<>(i, i + 1, 1L)));

        assertEquals(0L, dijkstra.getDistance(3, 3));
    }

    @Test
    void getDistanceNotFound() {
        var dijkstra = new Dijkstra<>(EDGES::get);

        assertEquals(-1L, dijkstra.getDistance("A", "E"));
    }

    @Test
    void getDistanceToGoal() {
        var dijkstra =
                new Dijkstra<Integer>(i ->
                        List.of(
                                new WeightedEdge<>(i, i + 1, 1L),
                                new WeightedEdge<>(i, i * 2, 1L)));

        assertEquals(4L, dijkstra.getDistance(1, i -> i >= 10));
    }

    @Test
    void getDistances() {
        var dijkstra = new Dijkstra<>(EDGES::get);

        assertEquals(Map.of("A", 0L, "B", 1L, "C", 3L, "D", 6L), dijkstra.getDistances("A"));
    }

    @Test
    void getDistancesFromOrigins() {
        var dijkstra = new Dijkstra<>(EDGES::get);

        assertEquals(
                Map.of("B", 0L, "C", 2L, "D", 1L, "E", 0L),
                dijkstra.getDistances(List.of("B", "E")));
    }

    @Test
    void throwsIfNegativeWeight() {
        var dijkstra = new Dijkstra<Integer>(i -> List.of(new WeightedEdge<>(i, i + 1, -1L)));

        assertThrows(IllegalArgumentException.class, () -> dijkstra.getDistances(0));
    }
}
