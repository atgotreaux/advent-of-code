package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SpellTest {

    @ParameterizedTest
    @MethodSource("provideIsInstant")
    void isInstant(Spell spell, boolean expected) {
        assertEquals(expected, spell.isInstant());
    }

    private static Stream<Arguments> provideIsInstant() {
        return Stream.of(
                Arguments.of(Spell.MAGIC_MISSILE, true),
                Arguments.of(Spell.DRAIN, true),
                Arguments.of(Spell.SHIELD, false),
                Arguments.of(Spell.POISON, false),
                Arguments.of(Spell.RECHARGE, false));
    }
}
