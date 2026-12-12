package com.gotreaux.aoc.puzzles.year2026.day10;

import com.gotreaux.aoc.utils.matrix.Cell;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

record Broadcast(Collection<Cell> robots) {

    Broadcast move(Function<Cell, Cell> step) {
        return new Broadcast(robots.stream().map(step).toList());
    }

    boolean all(Predicate<Cell> predicate) {
        return robots.stream().allMatch(predicate);
    }

    int sum(ToIntFunction<Cell> measure) {
        return robots.stream().mapToInt(measure).sum();
    }

    int max(ToIntFunction<Cell> measure) {
        return robots.stream().mapToInt(measure).max().orElse(0);
    }
}
