package com.gotreaux.aoc.puzzles.year2026.day3;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Position implements LabeledEnum<Character> {
    TREE('#'),
    GROUND('.');

    private final char label;

    Position(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
