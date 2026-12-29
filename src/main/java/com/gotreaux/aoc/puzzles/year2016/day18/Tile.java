package com.gotreaux.aoc.puzzles.year2016.day18;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Tile implements LabeledEnum<Character> {
    SAFE('.'),
    TRAP('^');

    private final char label;

    Tile(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
