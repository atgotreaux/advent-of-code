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

class JumpInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> JumpInstruction.of("jmp a 0"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> JumpInstruction.of("jio 0"));
    }

    @Test
    void throwsIfOffsetZero() {
        assertThrows(IllegalArgumentException.class, () -> JumpInstruction.of("jmp 0"));
    }

    @ParameterizedTest
    @MethodSource("provideAdvance")
    void advance(int instructionIndex, int offset, int expectedIndex) {
        Instruction instruction = new JumpInstruction(offset);
        var registers = Map.of("a", 0, "b", 200);

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 100})
    void execute(int value) {
        Instruction instruction = new JumpInstruction(1);

        var registers = Map.of("a", value, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(registers, result);
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(Arguments.of(2, 1, 3), Arguments.of(0, 1, 1), Arguments.of(5, -4, 1));
    }
}
