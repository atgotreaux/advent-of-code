package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record MultiplyButton(int value) implements Button {

    public MultiplyButton {
        if (value < 0) {
            throw new IllegalArgumentException("Multiply value must be non-negative: " + value);
        }
    }

    @Override
    public int press(int input) {
        return Math.multiplyExact(input, value);
    }
}
