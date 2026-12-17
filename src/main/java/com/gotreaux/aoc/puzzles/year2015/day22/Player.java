package com.gotreaux.aoc.puzzles.year2015.day22;

record Player(int hitPoints, int mana) {

    Player {
        if (hitPoints < 0) {
            throw new IllegalArgumentException("Hit points must be non-negative");
        }

        if (mana < 0) {
            throw new IllegalArgumentException("Mana must be non-negative");
        }
    }

    Player takeDamage(int amount) {
        return new Player(Math.max(0, hitPoints - amount), mana);
    }

    Player heal(int amount) {
        return new Player(hitPoints + amount, mana);
    }

    boolean canCast(Spell spell) {
        return mana >= spell.getCost();
    }

    Player cast(Spell spell) {
        if (mana < spell.getCost()) {
            throw new IllegalArgumentException("Not enough mana to cast spell");
        }
        return new Player(hitPoints, mana - spell.getCost());
    }

    Player recharge(int amount) {
        return new Player(hitPoints, mana + amount);
    }
}
