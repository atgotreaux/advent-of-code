package com.gotreaux.aoc.utils.crypto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class KnotHashTest {

    private static final int LIST_SIZE = 5;

    @ParameterizedTest
    @MethodSource("provideTie")
    void tie(String input, int rounds, List<Integer> expected) {
        var knotHash = KnotHash.ofInts(input, LIST_SIZE);

        assertEquals(expected, knotHash.tie(rounds));
    }

    @Test
    void lengthsOfAscii() {
        var knotHash = KnotHash.ofAscii("1,2,3");

        assertEquals(List.of(49, 44, 50, 44, 51, 17, 31, 73, 47, 23), knotHash.lengths());
    }

    @ParameterizedTest
    @MethodSource("provideHash")
    void hash(String input, String expected) {
        assertEquals(expected, KnotHash.hash(input));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 6})
    void throwsIfInvalidLength(int length) {
        var lengths = List.of(length);

        assertThrows(IllegalArgumentException.class, () -> new KnotHash(lengths, LIST_SIZE));
    }

    private static Stream<Arguments> provideHash() {
        return Stream.of(
                Arguments.of("", "a2582a3a0e66e6e86e3812dcb672a272"),
                Arguments.of("AoC 2017", "33efeb34ea91902bb2f59c9920caa6cd"),
                Arguments.of("1,2,3", "3efbe78a8d82f29979031a4aa0b16a9d"),
                Arguments.of("1,2,4", "63960835bcdc130f0b66d7ff4f6a5a8e"));
    }

    private static Stream<Arguments> provideTie() {
        return Stream.of(
                Arguments.of("3", 1, List.of(2, 1, 0, 3, 4)),
                Arguments.of("3,4", 1, List.of(4, 3, 0, 1, 2)),
                Arguments.of("3,4,1", 1, List.of(4, 3, 0, 1, 2)),
                Arguments.of("3,4,1,5", 1, List.of(3, 4, 2, 1, 0)),
                Arguments.of("3,4,1,5", 2, List.of(2, 1, 4, 3, 0)),
                Arguments.of("3,0,4", 1, List.of(1, 2, 4, 3, 0)));
    }
}
