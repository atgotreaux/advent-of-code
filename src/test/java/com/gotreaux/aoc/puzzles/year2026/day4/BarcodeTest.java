package com.gotreaux.aoc.puzzles.year2026.day4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BarcodeTest {

    @Test
    void of() {
        var barcode = Barcode.of("roygbv?");

        assertEquals(
                List.of(
                        Instruction.RED,
                        Instruction.ORANGE,
                        Instruction.YELLOW,
                        Instruction.GREEN,
                        Instruction.BLUE,
                        Instruction.VIOLET,
                        Instruction.ILLEGIBLE),
                barcode.instructions());
    }

    @Test
    void throwsIfEmptyInstructions() {
        assertThrows(IllegalArgumentException.class, () -> Barcode.of(""));
    }

    @Test
    void throwsIfInvalidInstructions() {
        assertThrows(NoSuchElementException.class, () -> Barcode.of("x"));
    }

    @ParameterizedTest
    @MethodSource("provideShortestInstructionCount")
    void shortestInstructionCount(CharSequence sequence, int expectedCount) {
        var barcode = Barcode.of(sequence);

        assertEquals(expectedCount, barcode.shortestInstructionCount());
    }

    private static Stream<Arguments> provideShortestInstructionCount() {
        return Stream.of(
                Arguments.of("rgbrgbrgbr", 3),
                Arguments.of("?rv", 2),
                Arguments.of("o??v???y", 5),
                Arguments.of("??bg?v??", 4),
                Arguments.of("??b?????", 1),
                Arguments.of("???", 1),
                Arguments.of(
                        "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r",
                        16));
    }
}
