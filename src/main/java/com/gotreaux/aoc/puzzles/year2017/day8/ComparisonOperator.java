package com.gotreaux.aoc.puzzles.year2017.day8;

import com.gotreaux.aoc.utils.enums.LabeledEnum;

enum ComparisonOperator implements LabeledEnum<String> {
    EQ("=="),
    NE("!="),
    LT("<"),
    GT(">"),
    LTE("<="),
    GTE(">=");

    private final String label;

    ComparisonOperator(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    boolean evaluate(long left, long right) {
        return switch (this) {
            case EQ -> left == right;
            case NE -> left != right;
            case LT -> left < right;
            case GT -> left > right;
            case LTE -> left <= right;
            case GTE -> left >= right;
        };
    }
}
