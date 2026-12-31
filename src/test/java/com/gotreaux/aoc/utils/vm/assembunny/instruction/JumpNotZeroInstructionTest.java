package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class JumpNotZeroInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> JumpNotZeroInstruction.of("jnz a"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> JumpNotZeroInstruction.of("cpy a 2"));
    }

    @ParameterizedTest
    @MethodSource("provideAdvance")
    void advance(String line, int instructionIndex, long registerA, long registerC, int expected) {
        Instruction<Register> instruction = JumpNotZeroInstruction.of(line);
        var registers =
                Registers.ofEnum(
                        Register.class, Map.of(Register.A, registerA, Register.C, registerC));

        assertEquals(expected, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 1L, 2L, 100L})
    void execute(long value) {
        Instruction<Register> instruction = JumpNotZeroInstruction.of("jnz a 2");
        var registers =
                Registers.ofEnum(Register.class, Map.of(Register.A, value, Register.B, 200L));

        instruction.execute(registers);

        assertEquals(value, registers.get(Register.A));
        assertEquals(200L, registers.get(Register.B));
    }

    @Test
    void executeWithoutPrecedingLoopOnlyJumps() {
        var instructions =
                Stream.of("inc b", "inc b", "jnz a -5").map(InstructionFactory::of).toList();
        var machine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.A, 3L)));

        machine.run();

        assertEquals(-3, machine.getInstructionPointer());
        assertArrayEquals(new long[] {3L, 2L, 0L, 0L}, machine.getRegisterValues().toArray());
    }

    @Test
    void toggle() {
        assertEquals(CopyInstruction.of("cpy 1 c"), JumpNotZeroInstruction.of("jnz 1 c").toggle());
    }

    @Test
    void toggleTwiceRestoresInstruction() {
        var instruction = JumpNotZeroInstruction.of("jnz 1 2");

        assertEquals(instruction, instruction.toggle().toggle());
    }

    private static Stream<Arguments> provideAdvance() {
        return Stream.of(
                Arguments.of("jnz a 2", 10, 1L, 0L, 12),
                Arguments.of("jnz a 2", 10, 0L, 0L, 11),
                Arguments.of("jnz 1 c", 10, 0L, -3L, 7),
                Arguments.of("jnz 0 c", 10, 0L, -3L, 11));
    }
}
