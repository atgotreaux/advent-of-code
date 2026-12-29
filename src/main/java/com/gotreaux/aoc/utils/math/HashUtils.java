package com.gotreaux.aoc.utils.math;

public final class HashUtils {

    private static final long MULTIPLIER = 0x9E3779B97F4A7C15L;

    private HashUtils() {}

    public static int hash(int first, int second) {
        var packed = ((long) first << Integer.SIZE) | Integer.toUnsignedLong(second);

        return Long.hashCode(packed * MULTIPLIER);
    }
}
