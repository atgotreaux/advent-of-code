package com.gotreaux.aoc.utils.parse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.regex.PatternUtils;
import org.junit.jupiter.api.Test;

class TokensTest {

    @Test
    void splitWithLiteralDelimiterHandlesRegexMetacharacters() {
        var tokens = Tokens.split("a)b)c", ")");

        assertEquals(3, tokens.size());
        assertEquals("a", tokens.get(0));
        assertEquals("b", tokens.get(1));
        assertEquals("c", tokens.get(2));
    }

    @Test
    void splitExactWithDelimiterAndPattern() {
        var commaTokens = Tokens.splitExact("10,-20,3000000000", ",", 3);
        assertEquals(10, commaTokens.getInt(0));
        assertEquals(-20, commaTokens.getInt(1));
        assertEquals(3_000_000_000L, commaTokens.getLong(2));

        var whitespaceTokens = Tokens.splitExact("foo   bar", PatternUtils.ANY_WHITESPACE, 2);
        assertEquals("foo", whitespaceTokens.get(0));
        assertEquals("bar", whitespaceTokens.get(1));
    }

    @Test
    void requireSizeThrowsWhenCountDiffers() {
        var tokens = Tokens.split("a b", " ");

        assertThrows(IllegalArgumentException.class, () -> tokens.requireSize(3));
        assertThrows(IllegalArgumentException.class, () -> Tokens.splitExact("a b", " ", 1));
        assertThrows(
                IllegalArgumentException.class,
                () -> Tokens.splitExact("a b", PatternUtils.ANY_WHITESPACE, 3));
    }

    @Test
    void requireTokenValidatesExactMatch() {
        var tokens = Tokens.split("a inc 5 if b > 0", " ");

        tokens.requireToken(3, "if");
        assertThrows(IllegalArgumentException.class, () -> tokens.requireToken(3, "when"));
    }

    @Test
    void typedAccessorsParseEnumsAndCustomValues() {
        var tokens = Tokens.split("a inc 42", " ");

        assertEquals(TestCharLabel.ALPHA, tokens.getCharEnum(0, TestCharLabel.class));
        assertEquals(TestStringLabel.INCREASE, tokens.getEnum(1, TestStringLabel.class));
        var doubled = tokens.parse(2, token -> Integer.parseInt(token) * 2);
        assertEquals(84, doubled);
    }

    @Test
    void invalidEnumTokensThrowIllegalArgumentException() {
        var tokens = Tokens.split("z ab unknown", " ");

        assertThrows(
                IllegalArgumentException.class, () -> tokens.getCharEnum(0, TestCharLabel.class));
        assertThrows(
                IllegalArgumentException.class, () -> tokens.getCharEnum(1, TestCharLabel.class));
        assertThrows(
                IllegalArgumentException.class, () -> tokens.getEnum(2, TestStringLabel.class));
    }
}
