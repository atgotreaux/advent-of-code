package com.gotreaux.aoc.puzzles.year2015.day24;

import com.gotreaux.aoc.utils.collection.CombinationsOfSum;
import com.gotreaux.aoc.utils.collection.UniqueCombinationElements;
import com.gotreaux.aoc.utils.collection.VariableCombinationLength;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;

record Sleigh(List<Integer> packages) {

    Sleigh {
        if (packages.stream().anyMatch(i -> i < 1)) {
            throw new IllegalArgumentException("Package weight must be greater than 0");
        }
    }

    long idealQuantumEntanglement(int groupCount) {
        var totalWeight = packages.stream().mapToInt(Integer::intValue).sum();
        if (totalWeight % groupCount != 0) {
            throw new IllegalArgumentException(
                    "Total weight %d is not divisible by group count %d"
                            .formatted(totalWeight, groupCount));
        }

        var combinationsOfSum =
                new CombinationsOfSum(
                        totalWeight / groupCount,
                        VariableCombinationLength.NO,
                        UniqueCombinationElements.YES);

        var smallestGroups =
                IntStream.rangeClosed(1, packages.size())
                        .mapToObj(groupSize -> combinationsOfSum.of(packages, groupSize))
                        .filter(Predicate.not(List::isEmpty))
                        .findFirst()
                        .orElseThrow();

        return smallestGroups.stream().mapToLong(Sleigh::quantumEntanglement).min().orElseThrow();
    }

    static long quantumEntanglement(Collection<Integer> group) {
        return group.stream().mapToLong(Integer::longValue).reduce(1L, Math::multiplyExact);
    }
}
