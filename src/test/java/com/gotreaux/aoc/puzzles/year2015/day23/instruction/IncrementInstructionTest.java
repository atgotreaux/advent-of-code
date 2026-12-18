package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class IncrementInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> IncrementInstruction.of("inc a b"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> IncrementInstruction.of("hlf a"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8})
    void advance(int instructionIndex) {
        Instruction instruction = new IncrementInstruction("a");
        var registers = Map.of("a", 0);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(int initialValue, int expectedValue) {
        Instruction instruction = new IncrementInstruction("a");

        var registers = Map.of("a", initialValue, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(Map.of("a", expectedValue, "b", 200), result);
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(4, 5),
                Arguments.of(10, 11),
                Arguments.of(15, 16),
                Arguments.of(20, 21));
    }
}
