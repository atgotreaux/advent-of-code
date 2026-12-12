package com.gotreaux.aoc.utils.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class BFSTest {

    @Test
    void getDistance() {
        var graph = new Graph<String>();
        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("B", "C");

        var bfs = new BFS<>(graph);

        assertEquals(2, bfs.getDistance("A", "C"));
        assertEquals(1, bfs.getDistance("A", "B"));
        assertEquals(0, bfs.getDistance("A", "A"));
    }

    @Test
    void getDistanceShortestPath() {
        var graph = new Graph<String>();
        graph.addUndirectedEdge("A", "B");
        graph.addUndirectedEdge("B", "C");
        graph.addUndirectedEdge("C", "A");

        var bfs = new BFS<>(graph);

        assertEquals(1, bfs.getDistance("A", "C"));
    }

    @Test
    void getDistanceShortestPathMultiHop() {
        var graph = new Graph<String>();
        graph.addDirectedEdge("A", "E");
        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("B", "C");
        graph.addDirectedEdge("C", "D");
        graph.addDirectedEdge("E", "D");

        var bfs = new BFS<>(graph);

        assertEquals(2, bfs.getDistance("A", "D"));
        assertEquals(2, bfs.getDistances("A").get("D"));
    }

    @Test
    void getDistanceNotFound() {
        var graph = new Graph<String>();
        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("C", "C");

        var bfs = new BFS<>(graph);

        assertEquals(-1, bfs.getDistance("A", "C"));
    }

    @Test
    void getDistances() {
        var graph = new Graph<String>();
        graph.addDirectedEdge("A", "B");
        graph.addDirectedEdge("A", "C");
        graph.addDirectedEdge("B", "D");

        var bfs = new BFS<>(graph);
        var distances = bfs.getDistances("A");

        assertEquals(0, distances.get("A"));
        assertEquals(1, distances.get("B"));
        assertEquals(1, distances.get("C"));
        assertEquals(2, distances.get("D"));
        assertEquals(4, distances.size());
    }

    @Test
    void getDistancesWithMaxDepth() {
        var bfs = new BFS<Integer>(n -> List.of(n + 1, n + 2));

        assertEquals(Map.of(0, 0), bfs.getDistances(0, 0));
        assertEquals(Map.of(0, 0, 1, 1, 2, 1), bfs.getDistances(0, 1));
        assertEquals(Map.of(0, 0, 1, 1, 2, 1, 3, 2, 4, 2), bfs.getDistances(0, 2));
    }

    @Test
    void throwsIfNegativeMaxDepth() {
        var bfs = new BFS<Integer>(n -> List.of(n + 1));

        assertThrows(IllegalArgumentException.class, () -> bfs.getDistances(0, -1));
    }

    @Test
    void getDistancesFromOrigins() {
        var graph = new Graph<String>();
        graph.addUndirectedEdge("A", "B");
        graph.addUndirectedEdge("B", "C");
        graph.addUndirectedEdge("C", "D");
        graph.addUndirectedEdge("D", "E");
        graph.addUndirectedEdge("X", "Y");

        var bfs = new BFS<>(graph);
        var distances = bfs.getDistances(List.of("A", "E"));

        assertEquals(Map.of("A", 0, "B", 1, "C", 2, "D", 1, "E", 0), distances);
    }
}
