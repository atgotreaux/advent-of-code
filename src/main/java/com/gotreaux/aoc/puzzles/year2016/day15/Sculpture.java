package com.gotreaux.aoc.puzzles.year2016.day15;

import com.gotreaux.aoc.utils.math.Congruence;
import java.util.List;
import java.util.stream.IntStream;

record Sculpture(List<Disc> discs) {

    long firstCapsulePressTime() {
        var alignment =
                IntStream.range(0, discs.size())
                        .mapToObj(i -> discs.get(i).alignmentAtDepth(i + 1))
                        .reduce(Congruence.ANY, Congruence::intersect);

        return alignment.remainder();
    }
}
