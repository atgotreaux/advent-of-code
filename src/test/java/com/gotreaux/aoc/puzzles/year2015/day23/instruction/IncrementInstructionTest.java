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
        Instruction<Register> instruction = new IncrementInstruction(Register.A);
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(long initialValue, long expectedValue) {
        Instruction<Register> instruction = new IncrementInstruction(Register.A);
        var registers =
                Registers.ofEnum(
                        Register.class, Map.of(Register.A, initialValue, Register.B, 200L));

        instruction.execute(registers);

        assertEquals(expectedValue, registers.get(Register.A));
        assertEquals(200L, registers.get(Register.B));
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(4L, 5L),
                Arguments.of(10L, 11L),
                Arguments.of(15L, 16L),
                Arguments.of(20L, 21L));
    }
}
