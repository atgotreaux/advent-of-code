package com.gotreaux.aoc.utils.parse;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum TestCharLabel implements LabeledEnum<Character> {
    ALPHA('a'),
    BETA('b');

    private final char label;

    TestCharLabel(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
