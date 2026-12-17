package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class EffectTest {

    @ParameterizedTest
    @EnumSource(Spell.class)
    void of(Spell spell) {
        var effect = Effect.of(spell);

        assertEquals(spell.getTurns(), effect.turns());
    }

    @ParameterizedTest
    @EnumSource(
            value = Spell.class,
            names = {"SHIELD", "POISON", "RECHARGE"})
    void tick(Spell spell) {
        var effect = Effect.of(spell);

        effect = effect.tick();

        assertEquals(spell.getTurns() - 1, effect.turns());
    }

    @ParameterizedTest
    @EnumSource(Spell.class)
    void isActive(Spell spell) {
        var effect = Effect.of(spell);

        assertEquals(spell.getTurns() > 0, effect.isActive());
    }
}
