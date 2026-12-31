package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.LiteralOperand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class DecrementInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> DecrementInstruction.of("dec"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> DecrementInstruction.of("inc a"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8})
    void advance(int instructionIndex) {
        Instruction<Register> instruction =
                new DecrementInstruction(new RegisterOperand<>(Register.A));
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(long initialValue, long expectedValue) {
        Instruction<Register> instruction =
                new DecrementInstruction(new RegisterOperand<>(Register.A));
        var registers =
                Registers.ofEnum(
                        Register.class, Map.of(Register.A, initialValue, Register.B, 200L));

        instruction.execute(registers);

        assertEquals(expectedValue, registers.get(Register.A));
        assertEquals(200L, registers.get(Register.B));
    }

    @Test
    void executeSkipsLiteralTarget() {
        Instruction<Register> instruction = new DecrementInstruction(new LiteralOperand<>(2L));
        var registers = Registers.ofEnum(Register.class, Map.of(Register.A, 7L));

        instruction.execute(registers);

        assertArrayEquals(new long[] {7L, 0L, 0L, 0L}, registers.values().toArray());
        assertEquals(5, instruction.advance(4, registers));
    }

    @Test
    void toggle() {
        var target = new RegisterOperand<>(Register.A);

        assertEquals(new IncrementInstruction(target), new DecrementInstruction(target).toggle());
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(Arguments.of(1L, 0L), Arguments.of(0L, -1L), Arguments.of(43L, 42L));
    }
}
