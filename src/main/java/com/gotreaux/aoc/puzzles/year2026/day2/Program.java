package com.gotreaux.aoc.puzzles.year2026.day2;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.Comparator;
import java.util.List;

record Program(List<Waypoint> instructions) {

    private static final Waypoint START = Waypoint.RED;

    static Program of(CharSequence input) {
        var instructions =
                input.chars()
                        .mapToObj(codePoint -> EnumUtils.of(Waypoint.class, (char) codePoint))
                        .toList();

        return new Program(instructions);
    }

    int travelDistance() {
        var position = START;
        var distance = 0;
        for (var instruction : instructions) {
            distance += position.distanceTo(instruction);
            position = instruction;
        }
        return distance;
    }

    Program rearrange() {
        var rearranged =
                instructions.stream()
                        .sorted(Comparator.comparingInt(START::distanceTo).reversed())
                        .toList();

        return new Program(rearranged);
    }
}
