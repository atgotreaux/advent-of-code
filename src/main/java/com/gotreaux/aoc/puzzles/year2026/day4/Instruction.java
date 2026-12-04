package com.gotreaux.aoc.puzzles.year2026.day4;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Instruction implements LabeledEnum<Character> {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
    ILLEGIBLE('?');

    private final char label;

    Instruction(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
