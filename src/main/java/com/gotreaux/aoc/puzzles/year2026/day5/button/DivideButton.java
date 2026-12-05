package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record DivideButton(int value) implements Button {

    public DivideButton {
        if (value <= 0) {
            throw new IllegalArgumentException("Divide value must be positive: " + value);
        }
    }

    @Override
    public int press(int input) {
        return input / value;
    }
}
