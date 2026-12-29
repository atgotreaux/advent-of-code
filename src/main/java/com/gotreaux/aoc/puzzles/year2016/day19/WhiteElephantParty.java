package com.gotreaux.aoc.puzzles.year2016.day19;

import com.gotreaux.aoc.utils.math.MathUtils;

record WhiteElephantParty(long elves) {

    private static final long STEALING_LEFT_BASE = 2L;
    private static final long STEALING_ACROSS_BASE = 3L;

    WhiteElephantParty {
        if (elves < 1L) {
            throw new IllegalArgumentException("Party must have at least one elf");
        }
    }

    long winnerStealingLeft() {
        var power = MathUtils.floorPower(elves, STEALING_LEFT_BASE);

        var remainder = elves - power;

        return 2L * remainder + 1L;
    }

    long winnerStealingAcross() {
        var power = MathUtils.floorPower(elves, STEALING_ACROSS_BASE);
        if (elves == power) {
            return elves;
        }

        var remainder = elves - power;

        return remainder <= power ? remainder : 2L * remainder - power;
    }
}
