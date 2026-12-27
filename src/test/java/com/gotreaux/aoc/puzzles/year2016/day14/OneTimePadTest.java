package com.gotreaux.aoc.puzzles.year2016.day14;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class OneTimePadTest {

    @ParameterizedTest
    @MethodSource("provideFindKeyIndex")
    void findKeyIndex(
            Map<Integer, String> hashes, int lookaheadWindow, int keyCount, int expectedIndex) {
        var pad = new OneTimePad(index -> hashes.getOrDefault(index, "abcdef"), lookaheadWindow);

        assertEquals(expectedIndex, pad.findKeyIndex(keyCount));
    }

    @ParameterizedTest
    @MethodSource("provideRejectsNonPositiveLookaheadWindow")
    void rejectsNonPositiveLookaheadWindow(int lookaheadWindow) {
        assertThrows(
                IllegalArgumentException.class, () -> new OneTimePad(i -> "", lookaheadWindow));
    }

    @ParameterizedTest
    @MethodSource("provideRejectsNonPositiveKeyCount")
    void rejectsNonPositiveKeyCount(int keyCount) {
        var pad = new OneTimePad(i -> "", 1);

        assertThrows(IllegalArgumentException.class, () -> pad.findKeyIndex(keyCount));
    }

    private static Stream<Arguments> provideFindKeyIndex() {
        return Stream.of(
                Arguments.of(Map.of(0, "aaa", 1, "aaaaa"), 3, 1, 0),
                Arguments.of(Map.of(0, "aaa", 3, "aaaaa"), 3, 1, 0),
                Arguments.of(Map.of(0, "aaa", 4, "aaaaa", 1, "bbb", 2, "bbbbb"), 3, 1, 1),
                Arguments.of(Map.of(0, "aaaaa", 2, "bbb", 3, "bbbbb"), 3, 1, 2),
                Arguments.of(Map.of(0, "aaa", 1, "bbb", 2, "bbbbb", 3, "aaaaa"), 3, 1, 0),
                Arguments.of(Map.of(0, "aaa", 1, "bbb", 2, "bbbbb", 3, "aaaaa"), 3, 2, 1));
    }

    private static Stream<Arguments> provideRejectsNonPositiveLookaheadWindow() {
        return Stream.of(Arguments.of(0), Arguments.of(-1));
    }

    private static Stream<Arguments> provideRejectsNonPositiveKeyCount() {
        return Stream.of(Arguments.of(0), Arguments.of(-1));
    }
}
