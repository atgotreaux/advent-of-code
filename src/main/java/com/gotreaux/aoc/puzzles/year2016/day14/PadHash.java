package com.gotreaux.aoc.puzzles.year2016.day14;

import java.util.HashSet;
import java.util.Set;
import org.jspecify.annotations.Nullable;

record PadHash(@Nullable Character firstTriplet, Set<Character> quintuplets) {

    private static final int TRIPLET_LENGTH = 3;
    private static final int QUINTUPLET_LENGTH = 5;

    PadHash {
        quintuplets = Set.copyOf(quintuplets);
    }

    static PadHash of(CharSequence hash) {
        Character firstTriplet = null;
        Set<Character> quintuplets = Set.of();
        var runLength = 0;

        for (var i = 0; i < hash.length(); i++) {
            var current = hash.charAt(i);
            runLength = (i > 0 && current == hash.charAt(i - 1)) ? runLength + 1 : 1;
            if (runLength == TRIPLET_LENGTH && firstTriplet == null) {
                firstTriplet = current;
            } else if (runLength == QUINTUPLET_LENGTH) {
                if (quintuplets.isEmpty()) {
                    quintuplets = new HashSet<>();
                }
                quintuplets.add(current);
            }
        }

        return new PadHash(firstTriplet, quintuplets);
    }

    boolean hasQuintuplet(char c) {
        return quintuplets.contains(c);
    }
}
