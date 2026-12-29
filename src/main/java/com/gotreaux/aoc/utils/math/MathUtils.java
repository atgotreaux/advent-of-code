package com.gotreaux.aoc.utils.math;

public final class MathUtils {

    private MathUtils() {}

    public static long lcm(long x, long y) {
        return x * y / gcd(x, y);
    }

    static long gcd(long x, long y) {
        return y == 0L ? x : gcd(y, x % y);
    }

    public static long consecutiveSum(long x) {
        return Math.multiplyExact(x, Math.addExact(x, 1L)) / 2L;
    }

    public static long floorPower(long value, long base) {
        if (value < 1L) {
            throw new IllegalArgumentException("Value must be positive");
        }
        if (base < 2L) {
            throw new IllegalArgumentException("Base must be at least two");
        }

        var power = 1L;
        while (power <= value / base) {
            power *= base;
        }
        return power;
    }
}
