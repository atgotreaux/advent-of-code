package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record AppendButton(int value) implements Button {

    public AppendButton {
        if (value < 0) {
            throw new IllegalArgumentException("Append value must be non-negative: " + value);
        }
    }

    @Override
    public int press(int input) {
        var multiplier = 10;
        for (var remaining = value / 10; remaining > 0; remaining /= 10) {
            multiplier = Math.multiplyExact(multiplier, 10);
        }

        return Math.multiplyExact(input, multiplier) + value;
    }
}
