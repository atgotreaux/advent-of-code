package com.gotreaux.aoc.utils.vm;

import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.LongStream;

public final class VirtualMachine<R> {

    private final List<Instruction<R>> instructions;
    private final Registers<R> registers;
    private int instructionPointer;

    public VirtualMachine(
            Collection<? extends Instruction<R>> instructions, Registers<R> registers) {
        this.instructions = List.copyOf(instructions);
        this.registers = registers.copy();
    }

    public int getInstructionPointer() {
        return instructionPointer;
    }

    public long getRegister(R register) {
        return registers.get(register);
    }

    public LongStream getRegisterValues() {
        return registers.values();
    }

    public void run() {
        while (isRunning()) {
            step();
        }
    }

    public void runUntil(Predicate<VirtualMachine<R>> haltCondition) {
        while (isRunning() && !haltCondition.test(this)) {
            step();
        }
    }

    public boolean isRunning() {
        return instructionPointer >= 0 && instructionPointer < instructions.size();
    }

    public boolean step() {
        if (!isRunning()) {
            return false;
        }

        var instruction = instructions.get(instructionPointer);
        instruction.execute(registers);
        instructionPointer = instruction.advance(instructionPointer, registers);

        return true;
    }
}
