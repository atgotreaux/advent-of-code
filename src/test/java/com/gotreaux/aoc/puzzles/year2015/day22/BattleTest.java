package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import org.junit.jupiter.api.Test;

class BattleTest {

    @Test
    void poisonExample() {
        var battle = Battle.of(new Player(10, 250), new Boss(13, 8));

        battle = battle.startPlayerTurn(Difficulty.NORMAL);
        battle = battle.cast(Spell.POISON);
        assertBattle(battle, 10, 77, 13, 0);

        battle = battle.bossTurn();
        assertBattle(battle, 2, 77, 10, 0);
        assertEquals(Set.of(new Effect(Spell.POISON, 5)), battle.effects());

        battle = battle.startPlayerTurn(Difficulty.NORMAL);
        assertBattle(battle, 2, 77, 7, 0);
        assertEquals(Set.of(new Effect(Spell.POISON, 4)), battle.effects());

        battle = battle.cast(Spell.MAGIC_MISSILE);
        assertBattle(battle, 2, 24, 3, 0);

        battle = battle.bossTurn();
        assertBattle(battle, 2, 24, 0, 0);
        assertTrue(battle.isWin());
    }

    @Test
    void rechargeExample() {
        var battle = Battle.of(new Player(10, 250), new Boss(14, 8));

        battle = battle.startPlayerTurn(Difficulty.NORMAL).cast(Spell.RECHARGE);
        assertBattle(battle, 10, 21, 14, 0);

        battle = battle.bossTurn();
        assertBattle(battle, 2, 122, 14, 0);
        assertEquals(Set.of(new Effect(Spell.RECHARGE, 4)), battle.effects());

        battle = battle.startPlayerTurn(Difficulty.NORMAL).cast(Spell.SHIELD);
        assertBattle(battle, 2, 110, 14, 7);

        battle = battle.bossTurn();
        assertBattle(battle, 1, 211, 14, 7);
        assertEquals(
                Set.of(new Effect(Spell.RECHARGE, 2), new Effect(Spell.SHIELD, 5)),
                battle.effects());

        battle = battle.startPlayerTurn(Difficulty.NORMAL).cast(Spell.DRAIN);
        assertBattle(battle, 3, 239, 12, 7);

        battle = battle.bossTurn();
        assertBattle(battle, 2, 340, 12, 7);
        assertEquals(Set.of(new Effect(Spell.SHIELD, 3)), battle.effects());

        battle = battle.startPlayerTurn(Difficulty.NORMAL).cast(Spell.POISON);
        assertBattle(battle, 2, 167, 12, 7);

        battle = battle.bossTurn();
        assertBattle(battle, 1, 167, 9, 7);

        battle = battle.startPlayerTurn(Difficulty.NORMAL).cast(Spell.MAGIC_MISSILE);
        assertBattle(battle, 1, 114, 2, 0);
        assertEquals(Set.of(new Effect(Spell.POISON, 4)), battle.effects());

        battle = battle.bossTurn();
        assertBattle(battle, 1, 114, 0, 0);
        assertTrue(battle.isWin());
    }

    @Test
    void leastManaToWin() {
        var battle = Battle.of(new Player(10, 250), new Boss(13, 8));

        assertEquals(226L, battle.leastManaToWin(Difficulty.NORMAL));
        assertTrue(
                Battle.of(new Player(10, 250), new Boss(14, 8)).leastManaToWin(Difficulty.NORMAL)
                        <= 641);
    }

    @Test
    void cannotCastAnActiveEffect() {
        var battle = Battle.of(new Player(10, 250), new Boss(14, 8)).cast(Spell.POISON);

        assertFalse(battle.canCast(Spell.POISON));
        assertThrows(IllegalArgumentException.class, () -> battle.cast(Spell.POISON));
    }

    @Test
    void canRecastAnEffectWhenItExpiresAtTurnStart() {
        var battle =
                new Battle(
                        new Player(10, 250),
                        new Boss(14, 8),
                        Set.of(new Effect(Spell.RECHARGE, 1)));

        battle = battle.startPlayerTurn(Difficulty.NORMAL);

        assertTrue(battle.canCast(Spell.RECHARGE));
    }

    @Test
    void hardModeDamageCanDefeatPlayerBeforeEffectsApply() {
        var battle = Battle.of(new Player(1, 250), new Boss(14, 8));

        battle = battle.startPlayerTurn(Difficulty.HARD);

        assertTrue(battle.isLoss());
    }

    @Test
    void cannotCastWithoutEnoughMana() {
        var battle = Battle.of(new Player(10, 52), new Boss(14, 8));

        assertThrows(IllegalArgumentException.class, () -> battle.cast(Spell.MAGIC_MISSILE));
    }

    private static void assertBattle(
            Battle battle, int playerHitPoints, int mana, int bossHitPoints, int armor) {
        assertEquals(playerHitPoints, battle.player().hitPoints());
        assertEquals(mana, battle.player().mana());
        assertEquals(bossHitPoints, battle.boss().hitPoints());
        assertEquals(armor, battle.calculateArmor());
    }
}
