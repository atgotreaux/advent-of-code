package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.random.RandomGenerator;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PlayerTest {

    @Test
    void throwsIfHitPointsAreNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Player(-10, 10));
    }

    @Test
    void throwsIfManaIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Player(10, -10));
    }

    @ParameterizedTest
    @MethodSource("provideTakeDamage")
    void takeDamage(Player player, int amount, int expected) {
        var damagedPlayer = player.takeDamage(amount);

        assertEquals(expected, damagedPlayer.hitPoints());
    }

    @Test
    void heal() {
        var generator = RandomGenerator.getDefault();

        var hitPoints = generator.nextInt(1, 10);
        var amount = generator.nextInt(1, 10);
        var healedPlayer = new Player(hitPoints, 250).heal(amount);

        assertEquals(hitPoints + amount, healedPlayer.hitPoints());
    }

    @ParameterizedTest
    @MethodSource("provideCanCast")
    void canCast(Player player, Spell spell, boolean expected) {
        assertEquals(expected, player.canCast(spell));
    }

    @Test
    void throwsIfNotEnoughMana() {
        var player = new Player(10, 200);

        assertThrows(IllegalArgumentException.class, () -> player.cast(Spell.RECHARGE));
    }

    @ParameterizedTest
    @MethodSource("provideCast")
    void cast(Player player, Spell spell, int expected) {
        var castedPlayer = player.cast(spell);

        assertEquals(expected, castedPlayer.mana());
    }

    @Test
    void recharge() {
        var generator = RandomGenerator.getDefault();

        var mana = generator.nextInt(1, 10);
        var amount = generator.nextInt(1, 10);
        var rechargedPlayer = new Player(10, mana).recharge(amount);

        assertEquals(mana + amount, rechargedPlayer.mana());
    }

    private static Stream<Arguments> provideTakeDamage() {
        return Stream.of(
                Arguments.of(new Player(10, 250), 8, 2), Arguments.of(new Player(10, 250), 20, 0));
    }

    private static Stream<Arguments> provideCanCast() {
        return Stream.of(
                Arguments.of(new Player(10, 250), Spell.POISON, true),
                Arguments.of(new Player(10, 77), Spell.MAGIC_MISSILE, true),
                Arguments.of(new Player(10, 24), Spell.MAGIC_MISSILE, false),
                Arguments.of(new Player(10, 250), Spell.RECHARGE, true),
                Arguments.of(new Player(10, 122), Spell.SHIELD, true),
                Arguments.of(new Player(10, 211), Spell.RECHARGE, false));
    }

    private static Stream<Arguments> provideCast() {
        return Stream.of(
                Arguments.of(new Player(10, 250), Spell.POISON, 77),
                Arguments.of(new Player(10, 77), Spell.MAGIC_MISSILE, 24),
                Arguments.of(new Player(10, 250), Spell.RECHARGE, 21),
                Arguments.of(new Player(10, 223), Spell.SHIELD, 110),
                Arguments.of(new Player(10, 312), Spell.DRAIN, 239));
    }
}
