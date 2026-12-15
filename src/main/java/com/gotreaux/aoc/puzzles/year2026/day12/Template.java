package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.graph.Dijkstra;
import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

record Template(Matrix<Character> names) {

    static Template of(List<String> lines) {
        return new Template(new Matrix<>(lines, new CharMatrixProvider()));
    }

    Deployment deploy(Map<Character, Deployment> deployments) {
        var dijkstra = new Dijkstra<Doorway>(doorway -> passages(doorway, deployments));

        return Deployment.of(door -> Doorway.of(door, names.getRowCount()), dijkstra::getDistances);
    }

    private Iterable<WeightedEdge<Doorway>> passages(
            Doorway doorway, Map<Character, Deployment> deployments) {
        var deployment = deployments.get(names.get(doorway.room()));

        var through =
                deployment.exits(doorway.door()).entrySet().stream()
                        .map(exit ->
                                new WeightedEdge<>(
                                        doorway, doorway.through(exit.getKey()), exit.getValue()));

        var across =
                Stream.of(doorway.adjoining())
                        .filter(adjoining -> names.isWithinBounds(adjoining.room()))
                        .map(adjoining -> new WeightedEdge<>(doorway, adjoining, 1L));

        return Stream.concat(through, across).toList();
    }
}
