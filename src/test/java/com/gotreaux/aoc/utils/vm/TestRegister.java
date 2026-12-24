package com.gotreaux.aoc.utils.vm;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

public enum TestRegister implements LabeledEnum<Character> {
    A('a'),
    B('b'),
    C('c');

    private final char label;

    TestRegister(char label) {
        this.label = label;
    }

    @Override
    public Character getLabel() {
        return label;
    }
}
