package com.gotreaux.aoc.puzzles.year2026.day2;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Waypoint implements LabeledEnum<Character> {
    RED('r', 0),
    ORANGE('o', 1),
    YELLOW('y', 2),
    GREEN('g', 3),
    BLUE('b', 4),
    VIOLET('v', 5);

    private static final int CYCLE_LENGTH = values().length;

    private final char label;
    private final int offset;

    Waypoint(char label, int offset) {
        this.label = label;
        this.offset = offset;
    }

    @Override
    public Character getLabel() {
        return label;
    }

    private int getOffset() {
        return offset;
    }

    int distanceTo(Waypoint other) {
        var distance = Math.floorMod(other.getOffset() - offset, CYCLE_LENGTH);
        return distance == 0 ? CYCLE_LENGTH : distance;
    }
}
