package com.gotreaux.aoc.puzzles.year2016.day25;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.assembunny.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

class MachineStateTest {

    @Test
    void of() {
        var instructions = Stream.of("inc a", "inc c").map(InstructionFactory::of).toList();
        var machine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.A, 7L)));

        var initialState = MachineState.of(machine);
        machine.step();
        var nextState = MachineState.of(machine);

        assertEquals(new MachineState(0, List.of(7L, 0L, 0L, 0L)), initialState);
        assertEquals(new MachineState(1, List.of(8L, 0L, 0L, 0L)), nextState);
    }
}
