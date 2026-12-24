package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NoOpInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> NoOpInstruction.of("nop"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> NoOpInstruction.of("acc +0"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 3, 7})
    void advance(int instructionIndex) {
        Instruction<Register> instruction = NoOpInstruction.of("nop +99");
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 5L, -10L})
    void execute(long value) {
        Instruction<Register> instruction = NoOpInstruction.of("nop +0");
        var registers = Registers.ofEnum(Register.class, Map.of(Register.ACCUMULATOR, value));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.ACCUMULATOR));
    }
}
