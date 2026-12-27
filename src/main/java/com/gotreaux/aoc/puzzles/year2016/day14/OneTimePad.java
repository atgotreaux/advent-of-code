package com.gotreaux.aoc.puzzles.year2016.day14;

import java.util.ArrayDeque;
import java.util.SequencedCollection;
import java.util.function.IntFunction;

final class OneTimePad {

    private final IntFunction<String> hashFunction;
    private final int lookaheadWindow;

    OneTimePad(IntFunction<String> hashFunction, int lookaheadWindow) {
        if (lookaheadWindow < 1) {
            throw new IllegalArgumentException(
                    "Lookahead window must be positive: %d".formatted(lookaheadWindow));
        }
        this.hashFunction = hashFunction;
        this.lookaheadWindow = lookaheadWindow;
    }

    int findKeyIndex(int keyCount) {
        if (keyCount < 1) {
            throw new IllegalArgumentException(
                    "Key count must be positive: %d".formatted(keyCount));
        }

        SequencedCollection<PadHash> window = new ArrayDeque<>(lookaheadWindow + 1);
        for (var i = 0; i < lookaheadWindow; i++) {
            window.addLast(PadHash.of(hashFunction.apply(i)));
        }

        var index = -1;
        var keysFound = 0;
        while (keysFound < keyCount) {
            index++;
            var padHash = PadHash.of(hashFunction.apply(Math.addExact(index, lookaheadWindow)));
            window.addLast(padHash);
            var current = window.removeFirst();
            var triplet = current.firstTriplet();
            if (triplet != null && window.stream().anyMatch(hash -> hash.hasQuintuplet(triplet))) {
                keysFound++;
            }
        }

        return index;
    }
}
