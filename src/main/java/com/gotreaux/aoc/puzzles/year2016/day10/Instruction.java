package com.gotreaux.aoc.puzzles.year2016.day10;

import java.util.regex.Pattern;

record Instruction(int id, Destination low, Destination high) {

    static final Pattern PATTERN =
            Pattern.compile(
                    "bot (?<id>\\d+) gives low to (?<low>((?:bot|output) \\d+)) and high to (?<high>((?:bot|output) \\d+))");

    static Instruction of(CharSequence line) {
        var matcher = PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid instruction: " + line);
        }

        var id = Integer.parseInt(matcher.group("id"));
        var low = Destination.of(matcher.group("low"));
        var high = Destination.of(matcher.group("high"));

        return new Instruction(id, low, high);
    }
}
