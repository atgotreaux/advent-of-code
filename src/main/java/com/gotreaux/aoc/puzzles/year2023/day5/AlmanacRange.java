package com.gotreaux.aoc.puzzles.year2023.day5;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.range.Range;
import java.util.Optional;

record AlmanacRange(Range source, long offset) {

    static AlmanacRange of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);

        var destinationStart = tokens.getLong(0);
        var sourceStart = tokens.getLong(1);
        var length = tokens.getLong(2);

        return new AlmanacRange(Range.ofSize(sourceStart, length), destinationStart - sourceStart);
    }

    Optional<Range> shiftOverlap(Range sources) {
        return source.intersect(sources).map(range -> range.shift(offset));
    }
}
