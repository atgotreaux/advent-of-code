package com.gotreaux.aoc.puzzles.year2020.day8;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2020.day8.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.HashSet;
import org.springframework.stereotype.Component;

@Component
public class HandheldHaltingPuzzle extends Puzzle {

    public HandheldHaltingPuzzle() {
        super(2020, 8);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        Collection<Integer> visitedInstructions = new HashSet<>(instructions.size());
        var machine = new VirtualMachine<>(instructions, Registers.ofEnum(Register.class));
        machine.runUntil(vm -> !visitedInstructions.add(vm.getInstructionPointer()));

        return new PuzzleOutput<>(machine.getRegister(Register.ACCUMULATOR), 0L);
    }
}
