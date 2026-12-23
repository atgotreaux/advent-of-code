package com.gotreaux.aoc.puzzles.year2016.day11;

import java.util.Comparator;

record Placement(Level generator, Level microchip) implements Comparable<Placement> {

    private static final Comparator<Placement> COMPARATOR =
            Comparator.comparing(Placement::generator).thenComparing(Placement::microchip);

    @Override
    public int compareTo(Placement other) {
        return COMPARATOR.compare(this, other);
    }
}
