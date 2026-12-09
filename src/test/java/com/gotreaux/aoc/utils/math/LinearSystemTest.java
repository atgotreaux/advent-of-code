package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LinearSystemTest {

    @Test
    void solvesDeterminedSystem() {
        var system = new LinearSystem<String>();
        system.addEquation(
                Map.of("x", Rational.of(2), "y", Rational.ONE, "z", Rational.ZERO), Rational.of(5));
        system.addEquation(Map.of("x", Rational.ONE, "y", Rational.of(-1)), Rational.of(1));

        var solution = system.solve();

        assertEquals(Map.of("x", Rational.of(2), "y", Rational.of(1)), solution);
    }

    @Test
    void solvesUnderdeterminedCoupledSystem() {
        var equations =
                List.of(
                        new LinearEquation<>(
                                Map.of("a", Rational.ONE, "b", Rational.ONE, "c", Rational.ONE),
                                Rational.of(10)),
                        new LinearEquation<>(
                                Map.of("a", Rational.ONE, "b", Rational.ONE), Rational.of(4)),
                        new LinearEquation<>(
                                Map.of("a", Rational.of(2), "b", Rational.of(2)), Rational.of(8)));

        var solution = new LinearSystem<>(equations).solve();

        assertEquals(Rational.of(6), solution.get("c"));
        assertFalse(solution.containsKey("a"));
        assertFalse(solution.containsKey("b"));
    }

    @Test
    void skipsFreeColumnWhenVariablesExceedEquations() {
        var system = new LinearSystem<String>();
        system.addEquation(Map.of("x", Rational.ONE, "y", Rational.ONE), Rational.of(5));
        system.addEquation(Map.of("z", Rational.of(2)), Rational.of(6));

        var solution = system.solve();

        assertEquals(Map.of("z", Rational.of(3)), solution);
    }

    @Test
    void stopsOncePivotRowsExhaustEquations() {
        var system = new LinearSystem<String>();
        system.addEquation(
                Map.of("a", Rational.ONE, "b", Rational.ONE, "c", Rational.ONE), Rational.of(6));

        assertEquals(Map.of(), system.solve());
    }

    @Test
    void throwsIfInconsistentSystem() {
        var system = new LinearSystem<String>();
        system.addEquation(Map.of("x", Rational.ONE), Rational.of(1));
        system.addEquation(Map.of("x", Rational.ONE), Rational.of(2));

        assertThrows(IllegalStateException.class, system::solve);
    }
}
