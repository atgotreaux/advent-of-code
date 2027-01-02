package com.gotreaux.aoc.utils.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PatternUtils {

    public static final Pattern ANY_WHITESPACE = Pattern.compile("\\s+");

    public static final Pattern BINARY = Pattern.compile("[01]+");

    public static final Pattern COLON_SPACE = Pattern.compile(": ");

    public static final Pattern COMMA_SPACE = Pattern.compile(", ");

    private PatternUtils() {}

    public static Matcher requireMatch(Pattern pattern, CharSequence input) {
        var matcher = pattern.matcher(input);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid input: " + input);
        }
        return matcher;
    }
}
