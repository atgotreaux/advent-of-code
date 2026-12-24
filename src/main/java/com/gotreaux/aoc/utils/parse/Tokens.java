package com.gotreaux.aoc.utils.parse;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.enums.LabeledEnum;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.regex.Pattern;

public final class Tokens {

    private final String input;
    private final List<String> values;

    private Tokens(String input, Collection<String> values) {
        this.input = input;
        this.values = List.copyOf(values);
    }

    public static Tokens split(String input, String delimiter) {
        return split(input, Pattern.compile(delimiter, Pattern.LITERAL));
    }

    public static Tokens split(String input, Pattern pattern) {
        return new Tokens(input, List.of(pattern.split(input, -1)));
    }

    public static Tokens splitExact(String input, String delimiter, int expectedSize) {
        var tokens = split(input, delimiter);
        tokens.requireSize(expectedSize);
        return tokens;
    }

    public static Tokens splitExact(String input, Pattern pattern, int expectedSize) {
        var tokens = split(input, pattern);
        tokens.requireSize(expectedSize);
        return tokens;
    }

    public int size() {
        return values.size();
    }

    void requireSize(int expectedSize) {
        if (values.size() != expectedSize) {
            throw new IllegalArgumentException(
                    "Expected %d tokens but found %d in: %s"
                            .formatted(expectedSize, values.size(), input));
        }
    }

    public void requireToken(int index, String expected) {
        var actual = get(index);
        if (!expected.equals(actual)) {
            throw new IllegalArgumentException(
                    "Expected token '%s' at index %d but found '%s' in: %s"
                            .formatted(expected, index, actual, input));
        }
    }

    public String get(int index) {
        return values.get(index);
    }

    public int getInt(int index) {
        return Integer.parseInt(get(index));
    }

    public long getLong(int index) {
        return Long.parseLong(get(index));
    }

    public <T> T parse(int index, Function<String, T> parser) {
        return parser.apply(get(index));
    }

    public <E extends Enum<E> & LabeledEnum<String>> E getEnum(int index, Class<E> enumClass) {
        var token = get(index);
        var value = EnumUtils.ofNullable(enumClass, token);
        if (value == null) {
            throw new IllegalArgumentException(
                    "Invalid token '%s' at index %d in: %s".formatted(token, index, input));
        }
        return value;
    }

    public <E extends Enum<E> & LabeledEnum<Character>> E getCharEnum(
            int index, Class<E> enumClass) {
        var token = get(index);
        var value = token.length() == 1 ? EnumUtils.ofNullable(enumClass, token.charAt(0)) : null;
        if (value == null) {
            throw new IllegalArgumentException(
                    "Invalid token '%s' at index %d in: %s".formatted(token, index, input));
        }
        return value;
    }
}
