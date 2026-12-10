package com.gotreaux.aoc.utils.regex;

import java.util.regex.Pattern;

public final class PatternUtils {

    public static final Pattern ANY_WHITESPACE = Pattern.compile("\\s+");

    public static final Pattern COLON_SPACE = Pattern.compile(": ");

    private PatternUtils() {}
}
