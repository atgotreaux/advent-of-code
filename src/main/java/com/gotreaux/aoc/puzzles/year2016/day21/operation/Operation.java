package com.gotreaux.aoc.puzzles.year2016.day21.operation;

public interface Operation {

    String apply(String password);

    String undo(String password);
}
