package com.gotreaux.aoc.puzzles.year2016.day25;

import com.gotreaux.aoc.utils.vm.VirtualMachine;
import java.util.List;

record MachineState(int instructionPointer, List<Long> registerValues) {

    static MachineState of(VirtualMachine<?> machine) {
        return new MachineState(
                machine.getInstructionPointer(), machine.getRegisterValues().boxed().toList());
    }
}
