package com.gotreaux.aoc.puzzles.year2015.day23;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

public enum Register implements LabeledEnum<Character> {
    A('a'),
    B('b');

    private final char label;

    Register(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
