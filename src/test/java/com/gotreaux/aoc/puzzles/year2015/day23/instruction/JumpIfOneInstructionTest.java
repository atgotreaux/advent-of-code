package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;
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
    void advance(int instructionIndex, long registerValue, int offset, int expectedIndex) {
        Instruction<Register> instruction = new JumpIfOneInstruction(Register.A, offset);
        var registers =
                Registers.ofEnum(
                        Register.class, Map.of(Register.A, registerValue, Register.B, 200L));

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 1L, 2L, 100L})
    void execute(long value) {
        Instruction<Register> instruction = new JumpIfOneInstruction(Register.A, 1);
        var registers =
                Registers.ofEnum(Register.class, Map.of(Register.A, value, Register.B, 200L));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.A));
        assertEquals(200L, registers.get(Register.B));
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(
                Arguments.of(0, 0L, 3, 1),
                Arguments.of(0, 1L, 3, 3),
                Arguments.of(0, 2L, 3, 1),
                Arguments.of(5, 1L, -3, 2));
    }
}
