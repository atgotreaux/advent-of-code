package com.gotreaux.aoc.puzzles.year2017.day8;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import org.springframework.stereotype.Component;

@Component
public class RegisterPuzzle extends Puzzle {

    public RegisterPuzzle() {
        super(2017, 8);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(RegisterInstruction::of).toList();

        var initialRegisters = Registers.<String>ofMap();
        instructions.forEach(instruction -> initialRegisters.set(instruction.target(), 0L));

        var maxRegisterValue = Long.MIN_VALUE;
        var machine = new VirtualMachine<>(instructions, initialRegisters);
        while (machine.isRunning()) {
            var instruction = instructions.get(machine.getInstructionPointer());
            machine.step();
            maxRegisterValue =
                    Math.max(maxRegisterValue, machine.getRegister(instruction.target()));
        }

        var largestRegisterValue = machine.getRegisterValues().max().orElseThrow();

        return new PuzzleOutput<>(largestRegisterValue, maxRegisterValue);
    }
}
