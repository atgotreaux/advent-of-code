package com.gotreaux.aoc.puzzles.year2026.day5.button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class ButtonFactoryTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Button expected) {
        assertEquals(expected, ButtonFactory.of(line));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "",
                "[]",
                "9",
                "[9",
                "9]",
                "[A]",
                "[*]",
                "[/0]",
                "[*-5]",
                "[1->]",
                "[->9]",
                "[1->2->3]"
            })
    void throwsIfInvalidButton(String line) {
        assertThrows(IllegalArgumentException.class, () -> ButtonFactory.of(line));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("[9]", new AppendButton(9)),
                Arguments.of("[12]", new AppendButton(12)),
                Arguments.of("[*9]", new MultiplyButton(9)),
                Arguments.of("[*11]", new MultiplyButton(11)),
                Arguments.of("[/2]", new DivideButton(2)),
                Arguments.of("[/7]", new DivideButton(7)),
                Arguments.of("[1->9]", new ReplaceButton(1, 9)),
                Arguments.of("[10->25]", new ReplaceButton(10, 25)),
                Arguments.of("[oct]", new OctalButton()),
                Arguments.of("[bksp]", new BackspaceButton()));
    }
}
