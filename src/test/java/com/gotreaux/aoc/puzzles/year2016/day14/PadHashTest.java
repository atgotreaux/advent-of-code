package com.gotreaux.aoc.puzzles.year2016.day14;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PadHashTest {

    @ParameterizedTest
    @MethodSource("provideFirstTriplet")
    void firstTriplet(CharSequence hash, @Nullable Character expectedTriplet) {
        var padHash = PadHash.of(hash);

        assertEquals(expectedTriplet, padHash.firstTriplet());
    }

    @ParameterizedTest
    @MethodSource("provideQuintuplets")
    void quintuplets(CharSequence hash, Set<Character> expectedQuintuplets) {
        var padHash = PadHash.of(hash);

        assertEquals(expectedQuintuplets, padHash.quintuplets());
    }

    @ParameterizedTest
    @MethodSource("provideHasQuintuplet")
    void hasQuintuplet(CharSequence hash, char candidate, boolean expected) {
        var padHash = PadHash.of(hash);

        assertEquals(expected, padHash.hasQuintuplet(candidate));
    }

    private static Stream<Arguments> provideFirstTriplet() {
        return Stream.of(
                Arguments.of("", null),
                Arguments.of("abcdef012345", null),
                Arguments.of("cc38887a5", '8'),
                Arguments.of("111222333", '1'),
                Arguments.of("0077777ab", '7'),
                Arguments.of("1110022222", '1'),
                Arguments.of("aaaaa0bbbbb", 'a'),
                Arguments.of("aaaaaaa", 'a'));
    }

    private static Stream<Arguments> provideQuintuplets() {
        return Stream.of(
                Arguments.of("", Set.of()),
                Arguments.of("abcdef012345", Set.of()),
                Arguments.of("cc38887a5", Set.of()),
                Arguments.of("111222333", Set.of()),
                Arguments.of("0077777ab", Set.of('7')),
                Arguments.of("1110022222", Set.of('2')),
                Arguments.of("aaaaa0bbbbb", Set.of('a', 'b')),
                Arguments.of("aaaaaaa", Set.of('a')));
    }

    private static Stream<Arguments> provideHasQuintuplet() {
        return Stream.of(
                Arguments.of("cc38887a5", '8', false),
                Arguments.of("0077777ab", '7', true),
                Arguments.of("0077777ab", '8', false),
                Arguments.of("aaaaa0bbbbb", 'b', true));
    }
}
