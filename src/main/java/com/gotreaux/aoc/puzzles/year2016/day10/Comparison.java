package com.gotreaux.aoc.puzzles.year2016.day10;

record Comparison(int id, int low, int high) {

    Comparison {
        if (low > high) {
            throw new IllegalArgumentException("low must be less than high");
        }
    }

    boolean compares(int first, int second) {
        return low == Math.min(first, second) && high == Math.max(first, second);
    }
}
