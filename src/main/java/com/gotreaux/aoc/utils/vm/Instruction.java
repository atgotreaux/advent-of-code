package com.gotreaux.aoc.utils.vm;

import com.gotreaux.aoc.utils.vm.registers.Registers;

public interface Instruction<R> {

    default void execute(Registers<R> registers) {}

    default void execute(Program<R> program, int instructionPointer, Registers<R> registers) {
        execute(registers);
    }

    default int advance(int instructionPointer, Registers<R> registers) {
        return Math.incrementExact(instructionPointer);
    }
}
