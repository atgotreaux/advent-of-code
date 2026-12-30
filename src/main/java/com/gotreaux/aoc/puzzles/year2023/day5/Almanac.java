package com.gotreaux.aoc.puzzles.year2023.day5;

import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.Collection;
import java.util.List;

record Almanac(Iterable<AlmanacMap> maps) {

    static Almanac of(Collection<List<String>> groups) {
        return new Almanac(groups.stream().map(AlmanacMap::of).toList());
    }

    RangeSet locationsOf(RangeSet seeds) {
        var numbers = seeds;

        for (var map : maps) {
            numbers = map.destinationsOf(numbers);
        }

        return numbers;
    }
}
