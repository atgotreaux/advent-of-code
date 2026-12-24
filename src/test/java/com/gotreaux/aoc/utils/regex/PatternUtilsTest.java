package com.gotreaux.aoc.utils.regex;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

class PatternUtilsTest {

    private static final Pattern ENTRY_PATTERN = Pattern.compile("(?<key>[a-z]+)=(?<value>-?\\d+)");

    @Test
    void requireMatchReturnsMatchedMatcher() {
        var matcher = PatternUtils.requireMatch(ENTRY_PATTERN, "count=-42");

        assertEquals("count", matcher.group("key"));
        assertEquals("-42", matcher.group("value"));
    }

    @Test
    void requireMatchThrowsWhenInputDoesNotMatch() {
        assertThrows(
                IllegalArgumentException.class,
                () -> PatternUtils.requireMatch(ENTRY_PATTERN, "invalid"));
    }
}
