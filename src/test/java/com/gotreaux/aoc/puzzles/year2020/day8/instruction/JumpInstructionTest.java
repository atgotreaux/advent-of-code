package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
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
        assertThrows(IllegalArgumentException.class, () -> JumpInstruction.of("jmp"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> JumpInstruction.of("nop +4"));
    }

    @ParameterizedTest
    @MethodSource("provideAdvance")
    void advance(int instructionIndex, String line, int expectedIndex) {
        Instruction<Register> instruction = JumpInstruction.of(line);
        var registers = Registers.ofEnum(Register.class);

        assertEquals(expectedIndex, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 5L, -10L})
    void execute(long value) {
        Instruction<Register> instruction = JumpInstruction.of("jmp +4");
        var registers = Registers.ofEnum(Register.class, Map.of(Register.ACCUMULATOR, value));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.ACCUMULATOR));
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(
                Arguments.of(2, "jmp +4", 6),
                Arguments.of(4, "jmp -3", 1),
                Arguments.of(7, "jmp -4", 3));
    }
}
