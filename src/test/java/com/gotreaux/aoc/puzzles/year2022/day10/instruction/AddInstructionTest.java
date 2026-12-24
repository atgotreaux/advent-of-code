package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class AddInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> AddInstruction.of("addx"));
        assertThrows(IllegalArgumentException.class, () -> AddInstruction.of("addx 1 2"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> AddInstruction.of("noop 1"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 5, 19})
    void advance(int instructionIndex) {
        Instruction<Register> instruction = AddInstruction.of("addx 3");
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(long initialValue, String line, long expectedValue) {
        Instruction<Register> instruction = AddInstruction.of(line);
        var registers = Registers.ofEnum(Register.class, Map.of(Register.X, initialValue));

        instruction.execute(registers);

        assertEquals(expectedValue, registers.get(Register.X));
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(1L, "addx 3", 4L),
                Arguments.of(4L, "addx -5", -1L),
                Arguments.of(10L, "addx 0", 10L));
    }
}
