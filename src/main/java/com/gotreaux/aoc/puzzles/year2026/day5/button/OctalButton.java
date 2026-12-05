package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record OctalButton() implements Button {

    @Override
    public int press(int input) {
        return Integer.parseInt(Integer.toString(input, 8), 10);
    }
}
