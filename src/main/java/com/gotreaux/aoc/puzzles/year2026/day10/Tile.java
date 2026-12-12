package com.gotreaux.aoc.puzzles.year2026.day10;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Tile implements LabeledEnum<Character> {
    PATH('.'),
    CRYSTAL('#'),
    ROBOT('@'),
    SHELTER('S');

    private final char label;

    Tile(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }

    boolean isOpen() {
        return this != CRYSTAL;
    }
}
