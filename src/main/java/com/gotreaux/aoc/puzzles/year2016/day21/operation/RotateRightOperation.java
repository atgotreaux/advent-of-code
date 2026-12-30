package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.text.StringUtils;

record RotateRightOperation(int steps) implements Operation {

    static final String LABEL = "rotate right";

    static RotateRightOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 4);

        return new RotateRightOperation(tokens.getInt(2));
    }

    @Override
    public String apply(String password) {
        return StringUtils.rotate(password, steps);
    }

    @Override
    public String undo(String password) {
        return StringUtils.rotate(password, -steps);
    }
}
