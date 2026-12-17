package com.gotreaux.aoc.puzzles.year2015.day22;

enum Spell {
    MAGIC_MISSILE(53, 4, 0, 0, 0, 0),
    DRAIN(73, 2, 2, 0, 0, 0),
    SHIELD(113, 0, 0, 7, 0, 6),
    POISON(173, 3, 0, 0, 0, 6),
    RECHARGE(229, 0, 0, 0, 101, 5);

    private final int cost;
    private final int damage;
    private final int heal;
    private final int armor;
    private final int mana;
    private final int turns;

    Spell(int cost, int damage, int heal, int armor, int mana, int turns) {
        this.cost = cost;
        this.damage = damage;
        this.heal = heal;
        this.armor = armor;
        this.mana = mana;
        this.turns = turns;
    }

    int getCost() {
        return cost;
    }

    int getDamage() {
        return damage;
    }

    int getHeal() {
        return heal;
    }

    int getArmor() {
        return armor;
    }

    int getMana() {
        return mana;
    }

    int getTurns() {
        return turns;
    }

    boolean isInstant() {
        return turns == 0;
    }
}
