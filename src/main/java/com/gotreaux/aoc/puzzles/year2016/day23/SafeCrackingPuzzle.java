package com.gotreaux.aoc.puzzles.year2016.day23;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.assembunny.instruction.InstructionFactory;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class SafeCrackingPuzzle extends Puzzle {

    private static final long EGGS = 7L;
    private static final long COLORED_EGGS = 12L;

    public SafeCrackingPuzzle() {
        super(2016, 23);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        return new PuzzleOutput<>(
                valueSentToSafe(instructions, EGGS), valueSentToSafe(instructions, COLORED_EGGS));
    }

    private static long valueSentToSafe(Collection<Instruction<Register>> instructions, long eggs) {
        var registers = Registers.ofEnum(Register.class, Map.of(Register.A, eggs));
        var machine = new VirtualMachine<>(instructions, registers);
        machine.run();

        return machine.getRegister(Register.A);
    }
}
