package com.gotreaux.aoc.puzzles.year2016.day12;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.assembunny.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LeonardosMonorailPuzzle extends Puzzle {

    public LeonardosMonorailPuzzle() {
        super(2016, 12);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        var firstMachine = new VirtualMachine<>(instructions, Registers.ofEnum(Register.class));
        firstMachine.run();

        var secondMachine =
                new VirtualMachine<>(
                        instructions, Registers.ofEnum(Register.class, Map.of(Register.C, 1L)));
        secondMachine.run();

        return new PuzzleOutput<>(
                firstMachine.getRegister(Register.A), secondMachine.getRegister(Register.A));
    }
}
