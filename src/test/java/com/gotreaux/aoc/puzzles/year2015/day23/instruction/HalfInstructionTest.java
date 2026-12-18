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

class HalfInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> HalfInstruction.of("hlf a b"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> HalfInstruction.of("tpl a"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8})
    void advance(int instructionIndex) {
        Instruction instruction = new HalfInstruction("a");
        var registers = Map.of("a", 0);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(int initialValue, int expectedValue) {
        Instruction instruction = new HalfInstruction("a");

        var registers = Map.of("a", initialValue, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(Map.of("a", expectedValue, "b", 200), result);
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(4, 2), Arguments.of(10, 5), Arguments.of(15, 7), Arguments.of(20, 10));
    }
}
