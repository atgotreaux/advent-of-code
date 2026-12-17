package com.gotreaux.aoc.puzzles.year2015.day22;

enum Difficulty {
    NORMAL(0),
    HARD(1);

    private final int playerTurnDamage;

    Difficulty(int playerTurnDamage) {
        this.playerTurnDamage = playerTurnDamage;
    }

    int getPlayerTurnDamage() {
        return playerTurnDamage;
    }
}
