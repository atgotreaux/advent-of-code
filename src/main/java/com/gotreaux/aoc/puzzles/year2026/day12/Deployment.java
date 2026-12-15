package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.matrix.Direction;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

record Deployment(Map<Direction, Map<Direction, Long>> steps) {

    static <T> Deployment of(
            Function<Direction, T> locate, Function<T, Map<T, ? extends Number>> search) {
        Map<Direction, Map<Direction, Long>> steps = new EnumMap<>(Direction.class);

        for (var entrance : Direction.cardinal()) {
            var distances = search.apply(locate.apply(entrance));
            Map<Direction, Long> exits = new EnumMap<>(Direction.class);
            for (var exit : Direction.cardinal()) {
                var distance = distances.get(locate.apply(exit));
                if (distance != null) {
                    exits.put(exit, distance.longValue());
                }
            }
            steps.put(entrance, exits);
        }

        return new Deployment(steps);
    }

    Map<Direction, Long> exits(Direction entrance) {
        return steps.get(entrance);
    }

    long fewestSteps(Direction entrance, Direction exit) {
        return exits(entrance).getOrDefault(exit, -1L);
    }
}
