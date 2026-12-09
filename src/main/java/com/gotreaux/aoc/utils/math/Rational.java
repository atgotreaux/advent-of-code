package com.gotreaux.aoc.utils.math;

import java.math.BigInteger;

public record Rational(BigInteger numerator, BigInteger denominator)
        implements Comparable<Rational> {

    public static final Rational ZERO = new Rational(BigInteger.ZERO, BigInteger.ONE);
    public static final Rational ONE = new Rational(BigInteger.ONE, BigInteger.ONE);

    public static Rational of(long value) {
        if (value == 0L) {
            return ZERO;
        }
        if (value == 1L) {
            return ONE;
        }
        return new Rational(BigInteger.valueOf(value), BigInteger.ONE);
    }

    public static Rational of(long numerator, long denominator) {
        return new Rational(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
    }

    public Rational {
        if (denominator.signum() == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        if (numerator.signum() == 0) {
            denominator = BigInteger.ONE;
        } else {
            if (denominator.signum() < 0) {
                numerator = numerator.negate();
                denominator = denominator.negate();
            }
            var gcd = numerator.gcd(denominator);
            if (!gcd.equals(BigInteger.ONE)) {
                numerator = numerator.divide(gcd);
                denominator = denominator.divide(gcd);
            }
        }
    }

    public boolean isZero() {
        return numerator.signum() == 0;
    }

    public boolean isInteger() {
        return denominator.equals(BigInteger.ONE);
    }

    public int intValueExact() {
        if (!isInteger()) {
            throw new ArithmeticException("Rational is not an integer: " + this);
        }
        return numerator.intValueExact();
    }

    public long longValueExact() {
        if (!isInteger()) {
            throw new ArithmeticException("Rational is not an integer: " + this);
        }
        return numerator.longValueExact();
    }

    public Rational add(Rational other) {
        if (other.isZero()) {
            return this;
        }
        if (isZero()) {
            return other;
        }
        return new Rational(
                numerator.multiply(other.denominator).add(other.numerator.multiply(denominator)),
                denominator.multiply(other.denominator));
    }

    public Rational subtract(Rational other) {
        if (other.isZero()) {
            return this;
        }
        if (isZero()) {
            return other.negate();
        }
        return new Rational(
                numerator
                        .multiply(other.denominator)
                        .subtract(other.numerator.multiply(denominator)),
                denominator.multiply(other.denominator));
    }

    public Rational multiply(Rational other) {
        if (isZero() || other.isZero()) {
            return ZERO;
        }
        return new Rational(
                numerator.multiply(other.numerator), denominator.multiply(other.denominator));
    }

    public Rational divide(Rational other) {
        if (other.isZero()) {
            throw new ArithmeticException("Division by zero");
        }
        if (isZero()) {
            return ZERO;
        }
        return new Rational(
                numerator.multiply(other.denominator), denominator.multiply(other.numerator));
    }

    public Rational negate() {
        if (isZero()) {
            return ZERO;
        }
        return new Rational(numerator.negate(), denominator);
    }

    @Override
    public int compareTo(Rational other) {
        return numerator
                .multiply(other.denominator)
                .compareTo(other.numerator.multiply(denominator));
    }
}
