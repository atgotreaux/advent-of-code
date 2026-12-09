package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class LinearEquationTest {

    @Test
    void stripsZeroCoefficients() {
        var equation =
                new LinearEquation<>(Map.of("x", Rational.ONE, "y", Rational.ZERO), Rational.of(5));

        assertEquals(Map.of("x", Rational.ONE), equation.coefficients());
    }

    @Test
    void isInconsistent() {
        assertTrue(new LinearEquation<String>(Map.of(), Rational.ONE).isInconsistent());
        assertFalse(new LinearEquation<String>(Map.of(), Rational.ZERO).isInconsistent());
        assertFalse(new LinearEquation<>(Map.of("x", Rational.ONE), Rational.ONE).isInconsistent());
    }

    @Test
    void normalizeDividesByPivotCoefficient() {
        var equation =
                new LinearEquation<>(
                        Map.of("x", Rational.of(2), "y", Rational.of(-4)), Rational.of(10));

        var normalized = equation.normalize("x");

        assertEquals(
                new LinearEquation<>(
                        Map.of("x", Rational.ONE, "y", Rational.of(-2)), Rational.of(5)),
                normalized);
        assertSame(normalized, normalized.normalize("x"));
    }

    @Test
    void normalizeThrowsIfPivotMissing() {
        var equation = new LinearEquation<>(Map.of("x", Rational.ONE), Rational.ONE);

        assertThrows(IllegalArgumentException.class, () -> equation.normalize("y"));
    }

    @Test
    void eliminateRemovesPivotVariable() {
        var pivot =
                new LinearEquation<>(
                        Map.of("x", Rational.ONE, "y", Rational.of(-1)), Rational.of(1));
        var target =
                new LinearEquation<>(
                        Map.of("x", Rational.of(2), "y", Rational.ONE), Rational.of(5));

        var eliminated = target.eliminate("x", pivot);

        assertEquals(new LinearEquation<>(Map.of("y", Rational.of(3)), Rational.of(3)), eliminated);
        assertSame(eliminated, eliminated.eliminate("x", pivot));
    }
}
