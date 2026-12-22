package com.gotreaux.aoc.puzzles.year2016.day10;

import java.util.List;
import java.util.Map;
import java.util.Optional;

record Result(List<Comparison> comparisons, Map<Integer, Integer> outputs) {

    int getComparisonId(int first, int second) {
        return comparisons.stream()
                .filter(comparison -> comparison.compares(first, second))
                .mapToInt(Comparison::id)
                .findFirst()
                .orElseThrow();
    }

    int getOutput(int id) {
        return Optional.ofNullable(outputs.get(id)).orElseThrow();
    }
}
