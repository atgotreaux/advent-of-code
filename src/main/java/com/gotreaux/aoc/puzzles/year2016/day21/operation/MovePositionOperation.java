package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;

record MovePositionOperation(int from, int to) implements Operation {

    static final String LABEL = "move position";

    static MovePositionOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 6);

        return new MovePositionOperation(tokens.getInt(2), tokens.getInt(5));
    }

    @Override
    public String apply(String password) {
        return new StringBuilder(password)
                .deleteCharAt(from)
                .insert(to, password.charAt(from))
                .toString();
    }

    @Override
    public String undo(String password) {
        Operation operation = new MovePositionOperation(to, from);

        return operation.apply(password);
    }
}
