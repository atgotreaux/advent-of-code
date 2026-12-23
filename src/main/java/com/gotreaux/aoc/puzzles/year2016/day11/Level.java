package com.gotreaux.aoc.puzzles.year2016.day11;

import com.gotreaux.aoc.utils.enums.LabeledEnum;
import java.util.List;

enum Level implements LabeledEnum<String> {
    FIRST("first"),
    SECOND("second"),
    THIRD("third"),
    FOURTH("fourth");

    private final String label;

    Level(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    List<Level> adjacent() {
        return switch (this) {
            case FIRST -> List.of(SECOND);
            case SECOND -> List.of(FIRST, THIRD);
            case THIRD -> List.of(SECOND, FOURTH);
            case FOURTH -> List.of(THIRD);
        };
    }
}
