package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Tile implements LabeledEnum<Character> {
    WALL('#'),
    FLOOR('.');

    private final char label;

    Tile(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
