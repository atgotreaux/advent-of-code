package com.gotreaux.aoc.puzzles.year2026.day8;

import com.gotreaux.aoc.utils.math.MathUtils;
import com.gotreaux.aoc.utils.regex.PatternUtils;
import java.util.stream.LongStream;

record PasswordGenerator(String seed, long passwordStart, int passwordLength) {

    static PasswordGenerator of(Iterable<String> input) {
        var seed = "";
        var passwordStart = 0L;
        var passwordLength = 0;

        for (var line : input) {
            var parts = PatternUtils.COLON_SPACE.split(line);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid input format: " + line);
            }
            switch (parts[0]) {
                case "Seed" -> seed = parts[1];
                case "Password start" -> passwordStart = Long.parseLong(parts[1]);
                case "Password length" -> passwordLength = Integer.parseInt(parts[1]);
                default -> throw new IllegalArgumentException("Unknown attribute: " + parts[0]);
            }
        }

        return new PasswordGenerator(seed, passwordStart, passwordLength);
    }

    PasswordGenerator {
        if (seed.length() < 2) {
            throw new IllegalArgumentException("Seed must be at least 2 characters long: " + seed);
        }
        if (passwordStart < 1) {
            throw new IllegalArgumentException("Password start must be positive: " + passwordStart);
        }
        if (passwordLength < 1) {
            throw new IllegalArgumentException(
                    "Password length must be positive: " + passwordLength);
        }
    }

    PasswordGenerator shiftStart(long offset) {
        return new PasswordGenerator(seed, passwordStart + offset, passwordLength);
    }

    String generate() {
        return LongStream.range(passwordStart, passwordStart + passwordLength)
                .mapToObj(this::letterAt)
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
                .toString();
    }

    private char letterAt(long position) {
        var current = position;
        while (current > seed.length()) {
            var appended = current - seed.length();
            var step = stepFor(appended);
            var distanceFromEnd = MathUtils.consecutiveSum(step) - appended;
            current = step + distanceFromEnd;
        }
        return seed.charAt(Math.toIntExact(current - 1));
    }

    private static long stepFor(long appended) {
        var step = Double.valueOf(Math.sqrt(2.0 * appended)).longValue();

        return MathUtils.consecutiveSum(step) < appended ? step + 1 : step;
    }
}
