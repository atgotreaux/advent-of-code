package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class RotateLetterOperationTest {

    @Test
    void of() {
        Operation expected = new RotateLetterOperation("b");

        assertEquals(expected, RotateLetterOperation.of("rotate based on position of letter b"));
    }

    @Test
    void throwsIfIncorrectTokenLength() {
        assertThrows(
                IllegalArgumentException.class,
                () -> RotateLetterOperation.of("rotate based on letter b"));
    }

    @ParameterizedTest
    @MethodSource("provideApply")
    void apply(Operation operation, String password, String expected) {
        assertEquals(expected, operation.apply(password));
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "b", "c", "d", "e", "f", "g", "h"})
    void undo(String letter) {
        Operation operation = new RotateLetterOperation(letter);

        assertEquals("abcdefgh", operation.undo(operation.apply("abcdefgh")));
    }

    @Test
    void throwsIfMissingLetter() {
        Operation operation = new RotateLetterOperation("z");

        assertThrows(IllegalArgumentException.class, () -> operation.apply("abcde"));
        assertThrows(IllegalArgumentException.class, () -> operation.undo("abcde"));
    }

    @Test
    void throwsIfUnreachablePassword() {
        Operation operation = new RotateLetterOperation("a");

        assertThrows(NoSuchElementException.class, () -> operation.undo("ab"));
    }

    private static Stream<Arguments> provideApply() {
        return Stream.of(
                Arguments.of(new RotateLetterOperation("b"), "abdec", "ecabd"),
                Arguments.of(new RotateLetterOperation("d"), "abcde", "bcdea"),
                Arguments.of(new RotateLetterOperation("d"), "ecabd", "decab"));
    }
}
