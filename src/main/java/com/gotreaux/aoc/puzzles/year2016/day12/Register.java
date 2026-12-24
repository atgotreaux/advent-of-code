package com.gotreaux.aoc.puzzles.year2016.day12;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

public enum Register implements LabeledEnum<Character> {
    A('a'),
    B('b'),
    C('c'),
    D('d');

    private final char label;

    Register(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
