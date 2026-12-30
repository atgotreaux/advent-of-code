package com.gotreaux.aoc.utils.text;

public final class StringUtils {

    private StringUtils() {}

    public static String rotate(String value, int distance) {
        if (value.isEmpty()) {
            return value;
        }

        var splitIndex = Math.floorMod(-distance, value.length());

        return value.substring(splitIndex) + value.substring(0, splitIndex);
    }
}
