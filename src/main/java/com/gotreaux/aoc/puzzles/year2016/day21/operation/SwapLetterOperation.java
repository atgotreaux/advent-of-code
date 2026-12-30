package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;

record SwapLetterOperation(String first, String second) implements Operation {

    static final String LABEL = "swap letter";

    static SwapLetterOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 6);

        return new SwapLetterOperation(tokens.get(2), tokens.get(5));
    }

    @Override
    public String apply(String password) {
        Operation swapPosition =
                new SwapPositionOperation(password.indexOf(first), password.indexOf(second));

        return swapPosition.apply(password);
    }

    @Override
    public String undo(String password) {
        return apply(password);
    }
}
