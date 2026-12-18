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

class JumpIfEvenInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfEvenInstruction.of("jie +1"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfEvenInstruction.of("jmp a, +1"));
    }

    @Test
    void throwsIfOffsetZero() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfEvenInstruction.of("jie a, 0"));
    }

    @ParameterizedTest
    @MethodSource("provideAdvance")
    void advance(int instructionIndex, int registerValue, int offset, int expectedIndex) {
        Instruction instruction = new JumpIfEvenInstruction("a", offset);
        var registers = Map.of("a", registerValue, "b", 200);

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 100})
    void execute(int value) {
        Instruction instruction = new JumpIfEvenInstruction("a", 1);

        var registers = Map.of("a", value, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(registers, result);
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(
                Arguments.of(0, 2, 3, 3),
                Arguments.of(0, 3, 3, 1),
                Arguments.of(2, 5, 1, 3),
                Arguments.of(3, 6, 1, 4));
    }
}
