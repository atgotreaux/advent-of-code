package com.gotreaux.aoc.utils.vm;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class VirtualMachineTest {

    @Test
    void runExecutesUntilInstructionPointerLeavesBounds() {
        Instruction<TestRegister> increment =
                new Instruction<>() {
                    @Override
                    public void execute(Registers<TestRegister> registers) {
                        registers.increment(TestRegister.A);
                    }
                };
        Instruction<TestRegister> jumpForward =
                new Instruction<>() {
                    @Override
                    public int advance(int instructionPointer, Registers<TestRegister> registers) {
                        return instructionPointer + 2;
                    }
                };
        Instruction<TestRegister> noOp = new Instruction<>() {};

        var instructions = List.of(increment, noOp, jumpForward, increment, increment);
        var machine = new VirtualMachine<>(instructions, Registers.ofEnum(TestRegister.class));

        assertTrue(machine.isRunning());
        machine.run();

        assertFalse(machine.isRunning());
        assertEquals(5, machine.getInstructionPointer());
        assertEquals(2L, machine.getRegister(TestRegister.A));
        assertArrayEquals(new long[] {2L, 0L, 0L}, machine.getRegisterValues().toArray());
        assertFalse(machine.step());
    }

    @Test
    void runHaltsOnNegativeInstructionPointer() {
        Instruction<TestRegister> jumpBack =
                new Instruction<>() {
                    @Override
                    public int advance(int instructionPointer, Registers<TestRegister> registers) {
                        return instructionPointer - 1;
                    }
                };
        var machine = new VirtualMachine<>(List.of(jumpBack), Registers.ofEnum(TestRegister.class));

        machine.run();

        assertFalse(machine.isRunning());
        assertEquals(-1, machine.getInstructionPointer());
    }

    @Test
    void runUntilStopsWhenPredicateMatches() {
        Instruction<TestRegister> increment =
                new Instruction<>() {
                    @Override
                    public void execute(Registers<TestRegister> registers) {
                        registers.increment(TestRegister.A);
                    }
                };
        Instruction<TestRegister> loopBack =
                new Instruction<>() {
                    @Override
                    public int advance(int instructionPointer, Registers<TestRegister> registers) {
                        return instructionPointer - 1;
                    }
                };
        Collection<Integer> visited = new HashSet<>();
        var machine =
                new VirtualMachine<>(
                        List.of(increment, loopBack), Registers.ofEnum(TestRegister.class));

        machine.runUntil(vm -> !visited.add(vm.getInstructionPointer()));

        assertTrue(machine.isRunning());
        assertEquals(0, machine.getInstructionPointer());
        assertEquals(1L, machine.getRegister(TestRegister.A));
    }

    @Test
    void defaultAdvanceThrowsOnOverflow() {
        Instruction<TestRegister> noOp = new Instruction<>() {};
        var registers = Registers.ofEnum(TestRegister.class);

        assertThrows(ArithmeticException.class, () -> noOp.advance(Integer.MAX_VALUE, registers));
    }
}
