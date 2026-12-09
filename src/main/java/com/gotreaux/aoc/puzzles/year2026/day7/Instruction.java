package com.gotreaux.aoc.puzzles.year2026.day7;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.math.LinearEquation;
import com.gotreaux.aoc.utils.math.Rational;
import java.util.HashMap;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;

record Instruction(Map<String, Rational> coefficients, Point constant) {

    private static final Rational TWO = Rational.of(2);
    private static final Rational MINUS_ONE = Rational.of(-1);

    private static final Pattern KNOWN_PATTERN =
            Pattern.compile("([A-Z]+) is at ([+-]?\\d+,[+-]?\\d+)");
    private static final Pattern RELATIVE_PATTERN =
            Pattern.compile("([A-Z]+) is ([+-]?\\d+,[+-]?\\d+) from ([A-Z]+)");
    private static final Pattern BETWEEN_PATTERN =
            Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");

    @Override
    public Map<String, Rational> coefficients() {
        return Map.copyOf(coefficients);
    }

    static Instruction of(CharSequence line) {
        var knownMatcher = KNOWN_PATTERN.matcher(line);
        if (knownMatcher.matches()) {
            return known(knownMatcher.group(1), Point.of(knownMatcher.group(2)));
        }

        var relativeMatcher = RELATIVE_PATTERN.matcher(line);
        if (relativeMatcher.matches()) {
            return relative(
                    relativeMatcher.group(1),
                    relativeMatcher.group(3),
                    Point.of(relativeMatcher.group(2)));
        }

        var betweenMatcher = BETWEEN_PATTERN.matcher(line);
        if (betweenMatcher.matches()) {
            return between(
                    betweenMatcher.group(1), betweenMatcher.group(2), betweenMatcher.group(3));
        }

        throw new IllegalArgumentException("Invalid instruction: " + line);
    }

    static Instruction known(String label, Point position) {
        return new Instruction(Map.of(label, Rational.ONE), position);
    }

    static Instruction relative(String label, String reference, Point offset) {
        Map<String, Rational> coefficients = new HashMap<>();
        coefficients.merge(label, Rational.ONE, Rational::add);
        coefficients.merge(reference, MINUS_ONE, Rational::add);
        return new Instruction(coefficients, offset);
    }

    static Instruction between(String label, String first, String second) {
        Map<String, Rational> coefficients = new HashMap<>();
        coefficients.merge(label, TWO, Rational::add);
        coefficients.merge(first, MINUS_ONE, Rational::add);
        coefficients.merge(second, MINUS_ONE, Rational::add);
        return new Instruction(coefficients, Point.ORIGIN);
    }

    LinearEquation<String> toEquation(ToIntFunction<Point> axis) {
        return new LinearEquation<>(coefficients, Rational.of(axis.applyAsInt(constant)));
    }
}
