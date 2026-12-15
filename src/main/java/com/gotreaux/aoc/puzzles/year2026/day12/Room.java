package com.gotreaux.aoc.puzzles.year2026.day12;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

record Room(char name, Template template, Floorplan floorplan) {

    private static final Pattern HEADER_PATTERN = Pattern.compile("Room \"(?<name>.)\":");

    static Room of(List<List<String>> sections) {
        var header = sections.getFirst().getFirst();
        var matcher = HEADER_PATTERN.matcher(header);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid room header: " + header);
        }

        return new Room(
                matcher.group("name").charAt(0),
                Template.of(sections.get(1)),
                Floorplan.of(sections.getLast()));
    }

    Deployment deployMundane() {
        return floorplan.deploy();
    }

    Deployment deployRecursive(Map<Character, Deployment> deployments) {
        return template.deploy(deployments);
    }
}
