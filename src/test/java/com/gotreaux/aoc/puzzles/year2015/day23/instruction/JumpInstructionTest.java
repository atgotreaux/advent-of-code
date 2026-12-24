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
        Instruction<Register> instruction = new JumpInstruction(offset);
        var registers = Registers.ofEnum(Register.class, Map.of(Register.B, 200L));

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 1L, 2L, 100L})
    void execute(long value) {
        Instruction<Register> instruction = new JumpInstruction(1);
        var registers =
                Registers.ofEnum(Register.class, Map.of(Register.A, value, Register.B, 200L));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.A));
        assertEquals(200L, registers.get(Register.B));
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(Arguments.of(2, 1, 3), Arguments.of(0, 1, 1), Arguments.of(5, -4, 1));
    }
}
