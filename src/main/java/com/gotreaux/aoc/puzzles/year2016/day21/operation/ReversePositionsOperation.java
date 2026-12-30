package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;

record ReversePositionsOperation(int start, int end) implements Operation {

    static final String LABEL = "reverse positions";

    static ReversePositionsOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 5);

        return new ReversePositionsOperation(tokens.getInt(2), tokens.getInt(4));
    }

    @Override
    public String apply(String password) {
        var exclusiveEnd = end + 1;
        var reversed = new StringBuilder(password.substring(start, exclusiveEnd)).reverse();

        return new StringBuilder(password)
                .replace(start, exclusiveEnd, reversed.toString())
                .toString();
    }

    @Override
    public String undo(String password) {
        return apply(password);
    }
}
