package com.gotreaux.aoc.puzzles.year2016.day10;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum DestinationType implements LabeledEnum<String> {
    BOT("bot"),
    OUTPUT("output");

    private final String label;

    DestinationType(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}
