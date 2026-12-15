package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.matrix.Direction;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

record Schematic(Map<Character, Room> rooms) {

    static Schematic of(Collection<List<String>> groups) {
        return new Schematic(
                groups.stream()
                        .gather(Gatherers.windowFixed(3))
                        .map(Room::of)
                        .collect(Collectors.toMap(Room::name, Function.identity())));
    }

    long fewestSteps(char workshop, int expansions) {
        var deployments = deployRecursive(deployMundane());
        for (var expansion = 0; expansion < expansions; expansion++) {
            deployments = deployRecursive(deployments);
        }
        return deployments.get(workshop).fewestSteps(Direction.WEST, Direction.EAST);
    }

    private Map<Character, Deployment> deployMundane() {
        return rooms.values().stream().collect(Collectors.toMap(Room::name, Room::deployMundane));
    }

    private Map<Character, Deployment> deployRecursive(Map<Character, Deployment> deployments) {
        return rooms.values().stream()
                .collect(Collectors.toMap(Room::name, room -> room.deployRecursive(deployments)));
    }
}
