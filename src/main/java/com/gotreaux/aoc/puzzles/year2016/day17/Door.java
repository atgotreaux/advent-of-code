package com.gotreaux.aoc.puzzles.year2016.day17;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum Door implements LabeledEnum<Character> {
    UP('U', 0, 0, -1),
    DOWN('D', 1, 0, 1),
    LEFT('L', 2, -1, 0),
    RIGHT('R', 3, 1, 0);

    private static final String OPEN = "bcdef";

    private final char label;
    private final int hashIndex;
    private final int dx;
    private final int dy;

    Door(char label, int hashIndex, int dx, int dy) {
        this.label = label;
        this.hashIndex = hashIndex;
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public Character getLabel() {
        return label;
    }

    Point move(Point position) {
        return position.translate(dx, dy);
    }

    boolean isOpen(CharSequence hash) {
        return OPEN.indexOf(hash.charAt(hashIndex)) >= 0;
    }
}
