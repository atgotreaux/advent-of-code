package com.gotreaux.aoc.puzzles.year2023.day5;

import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Stream;

record AlmanacMap(Collection<AlmanacRange> ranges) {

    static AlmanacMap of(Collection<String> group) {
        return new AlmanacMap(group.stream().skip(1).map(AlmanacRange::of).toList());
    }

    RangeSet destinationsOf(RangeSet sources) {
        var mappedSources = RangeSet.of(ranges.stream().map(AlmanacRange::source).toList());

        return sources.flatMap(source -> {
            var shifted =
                    ranges.stream()
                            .map(range -> range.shiftOverlap(source))
                            .flatMap(Optional::stream);
            var unmapped = mappedSources.complement(source).ranges().stream();

            return Stream.concat(shifted, unmapped).toList();
        });
    }
}
