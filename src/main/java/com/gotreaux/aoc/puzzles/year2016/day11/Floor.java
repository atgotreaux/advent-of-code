package com.gotreaux.aoc.puzzles.year2016.day11;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record Floor(Level level, Set<String> generators, Set<String> microchips) {

    private static final Pattern LINE =
            Pattern.compile("The (?<level>\\w+) floor contains (?<contents>.+)\\.");
    private static final Pattern GENERATOR = Pattern.compile("(?<element>\\w+) generator");
    private static final Pattern MICROCHIP =
            Pattern.compile("(?<element>\\w+)-compatible microchip");

    static Floor of(CharSequence line) {
        var matcher = LINE.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid floor line: " + line);
        }

        var level = EnumUtils.of(Level.class, matcher.group("level"));

        var contents = matcher.group("contents");
        var generators =
                GENERATOR
                        .matcher(contents)
                        .results()
                        .map(result -> result.group("element"))
                        .collect(Collectors.toUnmodifiableSet());
        var microchips =
                MICROCHIP
                        .matcher(contents)
                        .results()
                        .map(result -> result.group("element"))
                        .collect(Collectors.toUnmodifiableSet());

        return new Floor(level, generators, microchips);
    }

    Floor merge(Floor other) {
        if (level != other.level()) {
            throw new IllegalArgumentException(
                    "Cannot merge floor %s with %s".formatted(level, other.level()));
        }

        var mergedGenerators =
                Stream.concat(generators.stream(), other.generators().stream())
                        .collect(Collectors.toUnmodifiableSet());
        var mergedMicrochips =
                Stream.concat(microchips.stream(), other.microchips().stream())
                        .collect(Collectors.toUnmodifiableSet());

        return new Floor(level, mergedGenerators, mergedMicrochips);
    }
}
