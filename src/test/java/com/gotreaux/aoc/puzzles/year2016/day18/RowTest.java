package com.gotreaux.aoc.puzzles.year2016.day18;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RowTest {

    @ParameterizedTest
    @MethodSource("provideNext")
    void next(String input, String expected) {
        var row = Row.of(input);

        assertEquals(Row.of(expected), row.next());
    }

    @ParameterizedTest
    @MethodSource("provideSafeTiles")
    void safeTiles(String input, int expected) {
        var row = Row.of(input);

        assertEquals(expected, row.safeTiles());
    }

    @Test
    void throwsIfEmptyRow() {
        assertThrows(IllegalArgumentException.class, () -> Row.of(""));
    }

    @Test
    void throwsIfUnknownTile() {
        assertThrows(NoSuchElementException.class, () -> Row.of("..x"));
    }

    private static Stream<Arguments> provideNext() {
        return Stream.of(
                Arguments.of("..^^.", ".^^^^"),
                Arguments.of(".^^^^", "^^..^"),
                Arguments.of(".^^.^.^^^^", "^^^...^..^"),
                Arguments.of("^^^...^..^", "^.^^.^.^^."),
                Arguments.of("^.^^.^.^^.", "..^^...^^^"),
                Arguments.of("..^^...^^^", ".^^^^.^^.^"),
                Arguments.of(".^^^^.^^.^", "^^..^.^^.."),
                Arguments.of("^^..^.^^..", "^^^^..^^^."),
                Arguments.of("^^^^..^^^.", "^..^^^^.^^"),
                Arguments.of("^..^^^^.^^", ".^^^..^.^^"),
                Arguments.of(".^^^..^.^^", "^^.^^^..^^"));
    }

    private static Stream<Arguments> provideSafeTiles() {
        return Stream.of(Arguments.of("..^^.", 3), Arguments.of(".^^.^.^^^^", 3));
    }
}
