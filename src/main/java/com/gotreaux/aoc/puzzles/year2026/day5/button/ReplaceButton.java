package com.gotreaux.aoc.puzzles.year2026.day5.button;

public record ReplaceButton(int from, int to) implements Button {

    public ReplaceButton {
        if (from < 0 || to < 0) {
            throw new IllegalArgumentException(
                    "Replace values must be non-negative: %d->%d".formatted(from, to));
        }
    }

    @Override
    public int press(int input) {
        var replacement = String.valueOf(input).replace(String.valueOf(from), String.valueOf(to));

        return Integer.parseInt(replacement);
    }
}
