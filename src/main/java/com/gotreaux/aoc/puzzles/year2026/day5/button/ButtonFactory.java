package com.gotreaux.aoc.puzzles.year2026.day5.button;

import java.util.regex.Pattern;

public final class ButtonFactory {

    private static final Pattern APPEND_PATTERN = Pattern.compile("\\d+");
    private static final Pattern MULTIPLY_PATTERN = Pattern.compile("\\*\\d+");
    private static final Pattern DIVIDE_PATTERN = Pattern.compile("/\\d+");
    private static final Pattern REPLACE_PATTERN = Pattern.compile("\\d+->\\d+");

    private ButtonFactory() {}

    public static Button of(String line) {
        if (line.length() < 3 || line.charAt(0) != '[' || line.charAt(line.length() - 1) != ']') {
            throw new IllegalArgumentException("Invalid button type: " + line);
        }

        var label = line.substring(1, line.length() - 1);

        return switch (label) {
            case "bksp" -> new BackspaceButton();
            case "oct" -> new OctalButton();
            case String s when APPEND_PATTERN.matcher(s).matches() ->
                    new AppendButton(Integer.parseInt(s));
            case String s when MULTIPLY_PATTERN.matcher(s).matches() ->
                    new MultiplyButton(Integer.parseInt(s.substring(1)));
            case String s when DIVIDE_PATTERN.matcher(s).matches() ->
                    new DivideButton(Integer.parseInt(s.substring(1)));
            case String s when REPLACE_PATTERN.matcher(s).matches() -> {
                var parts = s.split("->");
                yield new ReplaceButton(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            }
            default -> throw new IllegalArgumentException("Invalid button type: " + line);
        };
    }
}
