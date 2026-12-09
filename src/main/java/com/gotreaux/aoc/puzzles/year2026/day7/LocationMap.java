package com.gotreaux.aoc.puzzles.year2026.day7;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.math.LinearSystem;
import com.gotreaux.aoc.utils.math.Rational;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.ToIntFunction;

record LocationMap(Map<String, Rational> xCoordinates, Map<String, Rational> yCoordinates) {

    static LocationMap of(Collection<Instruction> instructions) {
        var xCoordinates = solveAxis(instructions, Point::x);
        var yCoordinates = solveAxis(instructions, Point::y);
        return new LocationMap(xCoordinates, yCoordinates);
    }

    Point locate(String label) {
        return find(label)
                .orElseThrow(() -> new NoSuchElementException("Unknown location: " + label));
    }

    Optional<Point> find(String label) {
        var x = xCoordinates.get(label);
        var y = yCoordinates.get(label);
        if (x == null || y == null) {
            return Optional.empty();
        }
        return Optional.of(new Point(x.intValueExact(), y.intValueExact()));
    }

    private static Map<String, Rational> solveAxis(
            Collection<Instruction> instructions, ToIntFunction<Point> axis) {
        var equations =
                instructions.stream().map(instruction -> instruction.toEquation(axis)).toList();
        return new LinearSystem<>(equations).solve();
    }
}
