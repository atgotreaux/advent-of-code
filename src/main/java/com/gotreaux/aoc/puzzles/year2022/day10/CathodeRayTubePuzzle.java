package com.gotreaux.aoc.puzzles.year2022.day10;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2022.day10.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class CathodeRayTubePuzzle extends Puzzle {

    private static final int FIRST_SAMPLE_CYCLE = 20;
    private static final int SAMPLE_INTERVAL = 40;
    private static final int MAX_SAMPLE_CYCLE = 220;

    public CathodeRayTubePuzzle() {
        super(2022, 10);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().flatMap(InstructionFactory::of).toList();

        var machine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.X, 1L)));

        var sumOfSignalStrengths = 0L;
        while (machine.isRunning()) {
            var cycle = machine.getInstructionPointer() + 1;
            if (cycle <= MAX_SAMPLE_CYCLE && cycle % SAMPLE_INTERVAL == FIRST_SAMPLE_CYCLE) {
                sumOfSignalStrengths =
                        Math.addExact(
                                sumOfSignalStrengths,
                                Math.multiplyExact(cycle, machine.getRegister(Register.X)));
            }
            machine.step();
        }

        return new PuzzleOutput<>(sumOfSignalStrengths, 0L);
    }

    static long getSignalStrength(Collection<String> input, int cycles) {
        var instructions = input.stream().flatMap(InstructionFactory::of).toList();

        var machine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.X, 1L)));
        machine.runUntil(vm -> vm.getInstructionPointer() == cycles - 1);

        return Math.multiplyExact(cycles, machine.getRegister(Register.X));
    }
}
