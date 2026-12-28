package com.gotreaux.aoc.puzzles.year2016.day16;

import com.gotreaux.aoc.utils.regex.PatternUtils;

record DragonCurve(String initialState) {

    DragonCurve {
        PatternUtils.requireMatch(PatternUtils.BINARY, initialState);
    }

    boolean bitAt(int index) {
        var length = initialState.length();
        var stride = length + 1;
        var block = index / stride;
        var offset = index % stride;

        if (offset == length) {
            return separatorAt(block + 1);
        }
        if (block % 2 == 0) {
            return initialState.charAt(offset) == '1';
        }

        return initialState.charAt(length - 1 - offset) == '0';
    }

    private static boolean separatorAt(int separator) {
        var oddPart = separator >>> Integer.numberOfTrailingZeros(separator);

        return oddPart % 4 == 3;
    }
}
