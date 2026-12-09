package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RationalTest {

    @Test
    void throwsIfZeroDenominator() {
        assertThrows(IllegalArgumentException.class, () -> Rational.of(1, 0));
    }

    @ParameterizedTest
    @MethodSource("provideNormalization")
    void normalizesSignAndGcd(
            long numerator, long denominator, long expectedNumerator, long expectedDenominator) {
        var rational = Rational.of(numerator, denominator);

        assertEquals(BigInteger.valueOf(expectedNumerator), rational.numerator());
        assertEquals(BigInteger.valueOf(expectedDenominator), rational.denominator());
    }

    @Test
    void ofSingleValue() {
        assertEquals(Rational.ZERO, Rational.of(0));
        assertEquals(Rational.ONE, Rational.of(1));
        assertEquals(Rational.of(-5, 1), Rational.of(-5));
    }

    @Test
    void isZeroAndIsInteger() {
        assertTrue(Rational.ZERO.isZero());
        assertFalse(Rational.ONE.isZero());
        assertTrue(Rational.of(6, 3).isInteger());
        assertFalse(Rational.of(3, 2).isInteger());
    }

    @Test
    void intValueExact() {
        assertEquals(42, Rational.of(84, 2).intValueExact());
        assertThrows(ArithmeticException.class, () -> Rational.of(3, 2).intValueExact());
    }

    @Test
    void longValueExact() {
        assertEquals(10_000_000_000L, Rational.of(20_000_000_000L, 2).longValueExact());
        assertThrows(ArithmeticException.class, () -> Rational.of(3, 2).longValueExact());
    }

    @ParameterizedTest
    @MethodSource("provideAdd")
    void add(Rational left, Rational right, Rational expected) {
        assertEquals(expected, left.add(right));
    }

    @ParameterizedTest
    @MethodSource("provideSubtract")
    void subtract(Rational left, Rational right, Rational expected) {
        assertEquals(expected, left.subtract(right));
    }

    @ParameterizedTest
    @MethodSource("provideMultiply")
    void multiply(Rational left, Rational right, Rational expected) {
        assertEquals(expected, left.multiply(right));
    }

    @ParameterizedTest
    @MethodSource("provideDivide")
    void divide(Rational left, Rational right, Rational expected) {
        assertEquals(expected, left.divide(right));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> Rational.ONE.divide(Rational.ZERO));
    }

    @Test
    void negate() {
        assertEquals(Rational.ZERO, Rational.ZERO.negate());
        assertEquals(Rational.of(-3, 4), Rational.of(3, 4).negate());
    }

    @Test
    void compareToOrdersRationals() {
        var sorted =
                Stream.of(Rational.of(1, 2), Rational.of(-1, 3), Rational.ZERO, Rational.of(2, 3))
                        .sorted()
                        .toList();

        assertEquals(
                List.of(Rational.of(-1, 3), Rational.ZERO, Rational.of(1, 2), Rational.of(2, 3)),
                sorted);
        assertEquals(0, Rational.of(2, 4).compareTo(Rational.of(1, 2)));
    }

    private static Stream<Arguments> provideNormalization() {
        return Stream.of(
                Arguments.of(0L, 5L, 0L, 1L),
                Arguments.of(0L, -5L, 0L, 1L),
                Arguments.of(6L, 8L, 3L, 4L),
                Arguments.of(6L, -8L, -3L, 4L),
                Arguments.of(-6L, -8L, 3L, 4L),
                Arguments.of(3L, 5L, 3L, 5L));
    }

    private static Stream<Arguments> provideAdd() {
        return Stream.of(
                Arguments.of(Rational.of(1, 2), Rational.ZERO, Rational.of(1, 2)),
                Arguments.of(Rational.ZERO, Rational.of(1, 2), Rational.of(1, 2)),
                Arguments.of(Rational.of(1, 2), Rational.of(1, 3), Rational.of(5, 6)),
                Arguments.of(Rational.of(1, 2), Rational.of(-1, 2), Rational.ZERO));
    }

    private static Stream<Arguments> provideSubtract() {
        return Stream.of(
                Arguments.of(Rational.of(1, 2), Rational.ZERO, Rational.of(1, 2)),
                Arguments.of(Rational.ZERO, Rational.of(1, 2), Rational.of(-1, 2)),
                Arguments.of(Rational.of(1, 2), Rational.of(1, 3), Rational.of(1, 6)));
    }

    private static Stream<Arguments> provideMultiply() {
        return Stream.of(
                Arguments.of(Rational.ZERO, Rational.of(3, 4), Rational.ZERO),
                Arguments.of(Rational.of(3, 4), Rational.ZERO, Rational.ZERO),
                Arguments.of(Rational.of(2, 3), Rational.of(3, 4), Rational.of(1, 2)));
    }

    private static Stream<Arguments> provideDivide() {
        return Stream.of(
                Arguments.of(Rational.ZERO, Rational.of(3, 4), Rational.ZERO),
                Arguments.of(Rational.of(2, 3), Rational.of(4, 3), Rational.of(1, 2)));
    }
}
