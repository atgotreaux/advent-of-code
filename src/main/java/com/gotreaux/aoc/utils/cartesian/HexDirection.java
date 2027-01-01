package com.gotreaux.aoc.utils.cartesian;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

public enum HexDirection implements LabeledEnum<String> {
    NORTH("n"),
    SOUTH("s"),
    NORTHEAST("ne"),
    NORTHWEST("nw"),
    SOUTHEAST("se"),
    SOUTHWEST("sw");

    private final String label;

    HexDirection(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }
}
