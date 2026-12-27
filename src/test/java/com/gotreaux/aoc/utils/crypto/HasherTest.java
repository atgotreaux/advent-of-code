package com.gotreaux.aoc.utils.crypto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HasherTest {

    @ParameterizedTest
    @MethodSource("provideHash")
    void hash(String input, String expected) {
        var hasher = Hasher.md5();

        assertEquals(expected, hasher.hash(input));
    }

    @ParameterizedTest
    @MethodSource("provideHashContains")
    void hashContains(String input, CharSequence expectedSubstring) {
        var hasher = Hasher.md5();

        assertTrue(hasher.hash(input).contains(expectedSubstring));
    }

    @ParameterizedTest
    @MethodSource("provideHashWithRounds")
    void hashWithRounds(String input, int rounds, String expected) {
        var hasher = Hasher.md5();

        assertEquals(expected, hasher.hash(input, rounds));
    }

    @ParameterizedTest
    @MethodSource("provideReusesDigest")
    void reusesDigest(String firstInput, String secondInput, String expectedSecondHash) {
        var hasher = Hasher.md5();
        hasher.hash(firstInput);

        assertEquals(expectedSecondHash, hasher.hash(secondInput));
    }

    @ParameterizedTest
    @MethodSource("provideRejectsNonPositiveRounds")
    void rejectsNonPositiveRounds(int rounds) {
        var hasher = Hasher.md5();

        assertThrows(IllegalArgumentException.class, () -> hasher.hash("abc0", rounds));
    }

    @Test
    void throwsIfAlgorithmNotFound() {
        assertThrows(IllegalStateException.class, () -> new Hasher("INVALID"));
    }

    private static Stream<Arguments> provideHash() {
        return Stream.of(
                Arguments.of("abcdef609043", "000001dbbfa3a5c83a2d506429c7b00e"),
                Arguments.of("pqrstuv1048970", "000006136ef2ff3b291c85725f17325c"),
                Arguments.of("abc0", "577571be4de9dcce85a041ba0410f29f"));
    }

    private static Stream<Arguments> provideHashContains() {
        return Stream.of(
                Arguments.of("abc18", "cc38887a5"),
                Arguments.of("abc39", "eee"),
                Arguments.of("abc816", "eeeee"));
    }

    private static Stream<Arguments> provideHashWithRounds() {
        return Stream.of(
                Arguments.of("abc0", 1, "577571be4de9dcce85a041ba0410f29f"),
                Arguments.of("abc0", 2, "eec80a0c92dc8a0777c619d9bb51e910"),
                Arguments.of("abc0", 3, "16062ce768787384c81fe17a7a60c7e3"),
                Arguments.of("abc0", 2017, "a107ff634856bb300138cac6568c0f24"));
    }

    private static Stream<Arguments> provideReusesDigest() {
        return Stream.of(
                Arguments.of("abc0", "abcdef609043", "000001dbbfa3a5c83a2d506429c7b00e"),
                Arguments.of("abcdef609043", "abc0", "577571be4de9dcce85a041ba0410f29f"));
    }

    private static Stream<Arguments> provideRejectsNonPositiveRounds() {
        return Stream.of(Arguments.of(0), Arguments.of(-1));
    }
}
