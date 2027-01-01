package com.gotreaux.aoc.puzzles.year2016.day25;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.assembunny.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.OptionalLong;
import java.util.stream.LongStream;
import org.springframework.stereotype.Component;

@Component
public class ClockSignalPuzzle extends Puzzle {

    private static final long LOWEST_INITIAL_VALUE = 1L;
    private static final long LOW = 0L;
    private static final long HIGH = 1L;

    public ClockSignalPuzzle() {
        super(2016, 25);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        var lowestInitialValue =
                LongStream.iterate(LOWEST_INITIAL_VALUE, Math::incrementExact)
                        .filter(value -> transmitsClockSignal(instructions, value))
                        .findFirst()
                        .orElseThrow();

        return new PuzzleOutput<>(lowestInitialValue, 0L);
    }

    private static boolean transmitsClockSignal(
            Collection<Instruction<Register>> instructions, long initialValue) {
        var registers = Registers.ofEnum(Register.class, Map.of(Register.A, initialValue));
        var machine = new VirtualMachine<>(instructions, registers);

        Collection<MachineState> visitedStates = new HashSet<>();
        while (visitedStates.add(MachineState.of(machine))) {
            if (!transmits(machine, LOW) || !transmits(machine, HIGH)) {
                return false;
            }
        }

        return true;
    }

    private static boolean transmits(VirtualMachine<Register> machine, long signal) {
        return machine.nextOutput().equals(OptionalLong.of(signal));
    }
}
