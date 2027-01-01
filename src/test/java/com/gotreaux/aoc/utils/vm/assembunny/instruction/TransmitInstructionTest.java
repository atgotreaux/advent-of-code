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
import java.util.OptionalLong;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TransmitInstructionTest {

    @Test
    void of() {
        assertEquals(
                new TransmitInstruction(new RegisterOperand<>(Register.B)),
                TransmitInstruction.of("out b"));
        assertEquals(
                new TransmitInstruction(new LiteralOperand<>(1L)), TransmitInstruction.of("out 1"));
    }

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> TransmitInstruction.of("out a b"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> TransmitInstruction.of("inc a"));
    }

    @ParameterizedTest
    @MethodSource("provideOutput")
    void output(String line, long expected) {
        Instruction<Register> instruction = TransmitInstruction.of(line);
        var registers = Registers.ofEnum(Register.class, Map.of(Register.B, 5L));

        assertEquals(OptionalLong.of(expected), instruction.output(registers));
    }

    @Test
    void execute() {
        Instruction<Register> instruction = TransmitInstruction.of("out b");
        var registers = Registers.ofEnum(Register.class, Map.of(Register.B, 5L));

        instruction.execute(registers);

        assertArrayEquals(new long[] {0L, 5L, 0L, 0L}, registers.values().toArray());
    }

    @Test
    void toggle() {
        assertEquals(IncrementInstruction.of("inc a"), TransmitInstruction.of("out a").toggle());
    }

    private static Stream<Arguments> provideOutput() {
        return Stream.of(
                Arguments.of("out b", 5L), Arguments.of("out a", 0L), Arguments.of("out 1", 1L));
    }
}
