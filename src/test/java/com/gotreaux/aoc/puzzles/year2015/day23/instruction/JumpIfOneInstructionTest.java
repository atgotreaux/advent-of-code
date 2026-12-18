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

class JumpIfOneInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfOneInstruction.of("jio +1"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfOneInstruction.of("jie a, +1"));
    }

    @Test
    void throwsIfOffsetZero() {
        assertThrows(IllegalArgumentException.class, () -> JumpIfOneInstruction.of("jio a, 0"));
    }

    @ParameterizedTest
    @MethodSource("provideAdvance")
    void advance(int instructionIndex, int registerValue, int offset, int expectedIndex) {
        Instruction instruction = new JumpIfOneInstruction("a", offset);
        var registers = Map.of("a", registerValue, "b", 200);

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 100})
    void execute(int value) {
        Instruction instruction = new JumpIfOneInstruction("a", 1);

        var registers = Map.of("a", value, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(registers, result);
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(
                Arguments.of(0, 0, 3, 1),
                Arguments.of(0, 1, 3, 3),
                Arguments.of(0, 2, 3, 1),
                Arguments.of(5, 1, -3, 2));
    }
}
