package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record BackspaceButton() implements Button {

    @Override
    public int press(int input) {
        return input / 10;
    }
}
