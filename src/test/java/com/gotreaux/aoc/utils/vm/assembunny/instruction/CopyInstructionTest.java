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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CopyInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> CopyInstruction.of("cpy 1"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> CopyInstruction.of("inc 1 a"));
    }

    @Test
    void throwsIfInvalidTargetRegister() {
        assertThrows(IllegalArgumentException.class, () -> CopyInstruction.of("cpy 1 2"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 2, 4, 8})
    void advance(int instructionIndex) {
        Instruction<Register> instruction =
                new CopyInstruction(new LiteralOperand<>(41L), new RegisterOperand<>(Register.A));
        var registers = Registers.ofEnum(Register.class);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @Test
    void executeLiteralAndRegisterSource() {
        var registers = Registers.ofEnum(Register.class, Map.of(Register.A, 7L));

        CopyInstruction.of("cpy 41 b").execute(registers);
        CopyInstruction.of("cpy a c").execute(registers);

        assertEquals(7L, registers.get(Register.A));
        assertEquals(41L, registers.get(Register.B));
        assertEquals(7L, registers.get(Register.C));
        assertEquals(
                new CopyInstruction(
                        new RegisterOperand<>(Register.A), new RegisterOperand<>(Register.C)),
                CopyInstruction.of("cpy a c"));
    }

    @Test
    void executeSkipsLiteralTarget() {
        Instruction<Register> instruction =
                new CopyInstruction(new LiteralOperand<>(1L), new LiteralOperand<>(2L));
        var registers = Registers.ofEnum(Register.class, Map.of(Register.A, 7L));

        instruction.execute(registers);

        assertArrayEquals(new long[] {7L, 0L, 0L, 0L}, registers.values().toArray());
        assertEquals(5, instruction.advance(4, registers));
    }

    @Test
    void toggle() {
        assertEquals(JumpNotZeroInstruction.of("jnz 1 a"), CopyInstruction.of("cpy 1 a").toggle());
    }
}
