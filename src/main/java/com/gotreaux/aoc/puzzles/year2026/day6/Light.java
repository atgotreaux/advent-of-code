package com.gotreaux.aoc.puzzles.year2026.day6;

import java.util.Arrays;
import java.util.Collection;

record Light(int id, Collection<Integer> connections) {

    static Light of(String line) {
        var lightParts = line.split("-");
        if (lightParts.length != 2) {
            throw new IllegalArgumentException("Invalid light format");
        }

        var lightId = Integer.parseInt(lightParts[0]);

        var connections = Arrays.stream(lightParts[1].split(",")).map(Integer::parseInt).toList();

        return new Light(lightId, connections);
    }

    Light {
        if (connections.isEmpty()) {
            throw new IllegalArgumentException("Light must have at least one connection");
        }
    }
}
