package com.gotreaux.aoc.puzzles.year2015.day23;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2015.day23.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class OpeningTuringLockPuzzle extends Puzzle {

    public OpeningTuringLockPuzzle() {
        super(2015, 23);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        var firstMachine = new VirtualMachine<>(instructions, Registers.ofEnum(Register.class));
        firstMachine.run();

        var secondMachine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.A, 1L)));
        secondMachine.run();

        return new PuzzleOutput<>(
                firstMachine.getRegister(Register.B), secondMachine.getRegister(Register.B));
    }
}
