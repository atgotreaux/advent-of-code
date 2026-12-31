package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.LiteralOperand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ToggleInstructionTest {

    @Test
    void of() {
        assertEquals(
                new ToggleInstruction(new RegisterOperand<>(Register.A)),
                ToggleInstruction.of("tgl a"));
        assertEquals(
                new ToggleInstruction(new LiteralOperand<>(-2L)), ToggleInstruction.of("tgl -2"));
    }

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> ToggleInstruction.of("tgl a b"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> ToggleInstruction.of("inc a"));
    }

    @Test
    void toggle() {
        assertEquals(IncrementInstruction.of("inc a"), ToggleInstruction.of("tgl a").toggle());
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(Collection<String> lines, long initialValue, long expectedValue) {
        var instructions = lines.stream().map(InstructionFactory::of).toList();
        var machine =
                new VirtualMachine<>(
                        instructions,
                        Registers.ofEnum(Register.class, Map.of(Register.A, initialValue)));

        machine.run();

        assertEquals(expectedValue, machine.getRegister(Register.A));
    }

    @Test
    void executeSelfRunsReplacementOnNextVisit() {
        var instructions = Stream.of("tgl a", "jnz 1 -1").map(InstructionFactory::of).toList();
        var machine = new VirtualMachine<>(instructions, Registers.ofEnum(Register.class));

        machine.step();
        machine.step();
        assertEquals(0, machine.getInstructionPointer());
        assertEquals(0L, machine.getRegister(Register.A));

        machine.step();
        assertEquals(1, machine.getInstructionPointer());
        assertEquals(1L, machine.getRegister(Register.A));
    }

    @Test
    void executeLeavesOtherInstructionsAlone() {
        Instruction<Register> other =
                new Instruction<>() {
                    @Override
                    public void execute(Registers<Register> registers) {
                        registers.increment(Register.A);
                    }
                };
        var machine =
                new VirtualMachine<>(
                        List.of(ToggleInstruction.of("tgl 1"), other),
                        Registers.ofEnum(Register.class));

        machine.run();

        assertEquals(1L, machine.getRegister(Register.A));
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(List.of("tgl 1", "inc a"), 7L, 6L),
                Arguments.of(List.of("tgl a", "inc b", "inc a"), 2L, 1L),
                Arguments.of(List.of("tgl 1", "jnz 1 2", "inc a"), 7L, 8L),
                Arguments.of(List.of("jnz 1 3", "inc a", "jnz 1 4", "tgl -2", "jnz 1 -3"), 7L, 6L),
                Arguments.of(List.of("tgl -1", "inc a"), 7L, 8L),
                Arguments.of(List.of("tgl 2", "inc a"), 7L, 8L),
                Arguments.of(List.of("tgl a", "inc a"), (1L << 32) + 1L, (1L << 32) + 2L));
    }
}
