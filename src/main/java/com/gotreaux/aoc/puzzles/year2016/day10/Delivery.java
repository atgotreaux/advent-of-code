package com.gotreaux.aoc.puzzles.year2016.day10;

import java.util.regex.Pattern;

record Delivery(Destination destination, int chip) {

    static final Pattern PATTERN = Pattern.compile("value (?<chip>\\d+) goes to (?<bot>bot \\d+)");

    static Delivery of(CharSequence line) {
        var matcher = PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid delivery: " + line);
        }

        var destination = Destination.of(matcher.group("bot"));
        var chip = Integer.parseInt(matcher.group("chip"));

        return new Delivery(destination, chip);
    }
}
