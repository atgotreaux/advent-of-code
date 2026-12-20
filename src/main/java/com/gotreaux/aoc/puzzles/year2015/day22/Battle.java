package com.gotreaux.aoc.puzzles.year2015.day22;

import com.gotreaux.aoc.utils.graph.Dijkstra;
import com.gotreaux.aoc.utils.graph.edge.WeightedEdge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record Battle(Player player, Boss boss, Set<Effect> effects) {

    static Battle of(Player player, Boss boss) {
        return new Battle(player, boss, Set.of());
    }

    boolean isWin() {
        return boss.hitPoints() <= 0;
    }

    boolean isLoss() {
        return player.hitPoints() <= 0;
    }

    int calculateArmor() {
        return effects.stream().mapToInt(effect -> effect.spell().getArmor()).sum();
    }

    long leastManaToWin(Difficulty difficulty) {
        var dijkstra = new Dijkstra<Battle>(battle -> battle.getNextRounds(difficulty));

        return dijkstra.getDistance(this, Battle::isWin);
    }

    private List<WeightedEdge<Battle>> getNextRounds(Difficulty difficulty) {
        var afterPlayerStart = startPlayerTurn(difficulty);
        if (afterPlayerStart.isLoss()) {
            return List.of();
        }
        if (afterPlayerStart.isWin()) {
            return List.of(new WeightedEdge<>(this, afterPlayerStart, 0));
        }

        Collection<WeightedEdge<Battle>> rounds = new ArrayList<>();
        for (var spell : Spell.values()) {
            if (!afterPlayerStart.canCast(spell)) {
                continue;
            }

            var afterCast = afterPlayerStart.cast(spell);
            var afterBossTurn = afterCast.bossTurn();
            if (!afterBossTurn.isLoss()) {
                rounds.add(new WeightedEdge<>(this, afterBossTurn, spell.getCost()));
            }
        }
        return List.copyOf(rounds);
    }

    Battle startPlayerTurn(Difficulty difficulty) {
        var battle = new Battle(player.takeDamage(difficulty.getPlayerTurnDamage()), boss, effects);

        return battle.isLoss() ? battle : battle.applyEffects();
    }

    Battle applyEffects() {
        var effectsAtTurnStart = effects;
        var remainingEffects =
                effectsAtTurnStart.stream()
                        .map(Effect::tick)
                        .filter(Effect::isActive)
                        .collect(Collectors.toSet());
        var battle = new Battle(player, boss, remainingEffects);

        for (var effect : effectsAtTurnStart) {
            battle = battle.apply(effect.spell());
        }

        return battle;
    }

    boolean canCast(Spell spell) {
        return player.canCast(spell)
                && effects.stream().noneMatch(effect -> effect.spell() == spell);
    }

    Battle cast(Spell spell) {
        if (!canCast(spell)) {
            throw new IllegalArgumentException("Cannot cast spell: " + spell);
        }

        var caster = player.cast(spell);

        if (spell.isInstant()) {
            return new Battle(caster, boss, effects).apply(spell);
        }

        return new Battle(
                caster,
                boss,
                Stream.concat(effects.stream(), Stream.of(Effect.of(spell)))
                        .collect(Collectors.toSet()));
    }

    Battle bossTurn() {
        if (isWin()) {
            return this;
        }

        var battle = applyEffects();
        if (battle.isWin()) {
            return battle;
        }

        var damage = Math.max(1, boss.damage() - battle.calculateArmor());

        return new Battle(battle.player().takeDamage(damage), battle.boss(), battle.effects());
    }

    private Battle apply(Spell spell) {
        return new Battle(
                player.heal(spell.getHeal()).recharge(spell.getMana()),
                boss.takeDamage(spell.getDamage()),
                effects);
    }
}
