package com.gotreaux.aoc.utils.vm;

import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.OptionalLong;
import java.util.function.Predicate;
import java.util.stream.LongStream;

public final class VirtualMachine<R> {

    private final Program<R> program;
    private final Registers<R> registers;
    private int instructionPointer;

    public VirtualMachine(
            Collection<? extends Instruction<R>> instructions, Registers<R> registers) {
        program = new Program<>(instructions);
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

    public OptionalLong nextOutput() {
        while (isRunning()) {
            var instruction = program.get(instructionPointer);
            var output = instruction.output(registers);

            step();

            if (output.isPresent()) {
                return output;
            }
        }

        return OptionalLong.empty();
    }

    public boolean isRunning() {
        return program.contains(instructionPointer);
    }

    public boolean step() {
        if (!isRunning()) {
            return false;
        }

        var instruction = program.get(instructionPointer);
        instruction.execute(program, instructionPointer, registers);
        instructionPointer = instruction.advance(instructionPointer, registers);

        return true;
    }
}
