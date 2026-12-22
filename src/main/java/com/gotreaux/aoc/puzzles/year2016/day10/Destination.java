package com.gotreaux.aoc.puzzles.year2016.day10;

import com.gotreaux.aoc.utils.enums.EnumUtils;

record Destination(DestinationType type, int id) {

    static Destination of(String input) {
        var parts = input.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid destination format: " + input);
        }

        var type = EnumUtils.of(DestinationType.class, parts[0]);
        var id = Integer.parseInt(parts[1]);

        return new Destination(type, id);
    }
}
