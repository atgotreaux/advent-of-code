package com.gotreaux.aoc.puzzles.year2015.day22;

record Effect(Spell spell, int turns) {

    static Effect of(Spell spell) {
        return new Effect(spell, spell.getTurns());
    }

    Effect tick() {
        return new Effect(spell, turns - 1);
    }

    boolean isActive() {
        return turns > 0;
    }
}
