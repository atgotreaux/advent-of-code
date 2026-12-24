package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NoOpInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> NoOpInstruction.of("noop 1"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> NoOpInstruction.of("addx"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 5, 19})
    void advance(int instructionIndex) {
        Instruction<Register> instruction = NoOpInstruction.of("noop");
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {1L, 10L, -5L})
    void execute(long value) {
        Instruction<Register> instruction = NoOpInstruction.of("noop");
        var registers = Registers.ofEnum(Register.class, Map.of(Register.X, value));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.X));
    }
}
