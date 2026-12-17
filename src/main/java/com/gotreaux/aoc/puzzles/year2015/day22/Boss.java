package com.gotreaux.aoc.puzzles.year2015.day22;

import com.gotreaux.aoc.utils.regex.PatternUtils;

record Boss(int hitPoints, int damage) {

    static Boss of(Iterable<String> lines) {
        var hitPoints = 0;
        var damage = 0;

        for (var line : lines) {
            var parts = PatternUtils.COLON_SPACE.split(line);
            switch (parts[0]) {
                case "Hit Points" -> hitPoints = Integer.parseInt(parts[1]);
                case "Damage" -> damage = Integer.parseInt(parts[1]);
                default ->
                        throw new IllegalArgumentException("Unknown boss attribute: " + parts[0]);
            }
        }

        return new Boss(hitPoints, damage);
    }

    Boss {
        if (hitPoints < 0) {
            throw new IllegalArgumentException("Hit points must be non-negative");
        }
        if (damage < 1) {
            throw new IllegalArgumentException("Damage must be positive");
        }
    }

    Boss takeDamage(int amount) {
        return new Boss(Math.max(0, hitPoints - amount), damage);
    }
}
