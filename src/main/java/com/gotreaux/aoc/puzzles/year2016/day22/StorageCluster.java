package com.gotreaux.aoc.puzzles.year2016.day22;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.graph.AStar;
import java.util.Collection;
import java.util.Comparator;
import java.util.stream.Collectors;

record StorageCluster(Collection<StorageNode> nodes) {

    long numberOfViablePairs() {
        return nodes.stream()
                .mapToLong(node -> nodes.stream().filter(node::isViablePair).count())
                .sum();
    }

    long fewestStepsToAccessGoal() {
        var empty = nodes.stream().filter(StorageNode::isEmpty).findFirst().orElseThrow();

        var movable =
                nodes.stream()
                        .filter(node -> node.used() <= empty.available())
                        .map(StorageNode::location)
                        .collect(Collectors.toUnmodifiableSet());

        var goal =
                nodes.stream()
                        .map(StorageNode::location)
                        .filter(location -> location.y() == 0)
                        .max(Comparator.comparingInt(Point::x))
                        .orElseThrow();

        var search =
                AStar.<GridState>ofUnweighted(
                        state -> state.nextStates(movable),
                        state -> state.goal().manhattanDistance(Point.ORIGIN));

        return search.getDistance(
                new GridState(empty.location(), goal), state -> state.goal().equals(Point.ORIGIN));
    }
}
