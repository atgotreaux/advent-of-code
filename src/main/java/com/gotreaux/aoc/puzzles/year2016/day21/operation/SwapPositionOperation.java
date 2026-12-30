package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;

record SwapPositionOperation(int first, int second) implements Operation {

    static final String LABEL = "swap position";

    static SwapPositionOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 6);

        return new SwapPositionOperation(tokens.getInt(2), tokens.getInt(5));
    }

    @Override
    public String apply(String password) {
        var swapped = new StringBuilder(password);
        swapped.setCharAt(first, password.charAt(second));
        swapped.setCharAt(second, password.charAt(first));

        return swapped.toString();
    }

    @Override
    public String undo(String password) {
        return apply(password);
    }
}
