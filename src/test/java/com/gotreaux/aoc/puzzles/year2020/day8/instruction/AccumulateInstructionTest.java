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

class AccumulateInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> AccumulateInstruction.of("acc +1 +2"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> AccumulateInstruction.of("jmp +1"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 2, 5, 10})
    void advance(int instructionIndex) {
        Instruction<Register> instruction = AccumulateInstruction.of("acc +3");
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(long initialValue, String line, long expectedValue) {
        Instruction<Register> instruction = AccumulateInstruction.of(line);
        var registers =
                Registers.ofEnum(Register.class, Map.of(Register.ACCUMULATOR, initialValue));

        instruction.execute(registers);

        assertEquals(expectedValue, registers.get(Register.ACCUMULATOR));
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(0L, "acc +1", 1L),
                Arguments.of(1L, "acc +3", 4L),
                Arguments.of(4L, "acc -99", -95L));
    }
}
