package com.gotreaux.aoc.puzzles.year2016.day21;

import com.gotreaux.aoc.puzzles.year2016.day21.operation.Operation;
import java.util.List;

record Scrambler(List<Operation> operations) {

    String scramble(String password) {
        var scrambled = password;
        for (var operation : operations) {
            scrambled = operation.apply(scrambled);
        }
        return scrambled;
    }

    String unscramble(String password) {
        var unscrambled = password;
        for (var operation : operations.reversed()) {
            unscrambled = operation.undo(unscrambled);
        }
        return unscrambled;
    }
}
