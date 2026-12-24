package com.gotreaux.aoc.utils.parse;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum TestStringLabel implements LabeledEnum<String> {
    INCREASE("inc"),
    DECREASE("dec");

    private final String label;

    TestStringLabel(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}
