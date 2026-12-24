package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import java.util.stream.Stream;

public final class InstructionFactory {

    private InstructionFactory() {}

    public static Stream<Instruction<Register>> of(String line) {
        return switch (line) {
            case String s when s.startsWith(NoOpInstruction.LABEL) ->
                    Stream.of(NoOpInstruction.of(s));
            case String s when s.startsWith(AddInstruction.LABEL) ->
                    Stream.of(new NoOpInstruction(), AddInstruction.of(s));
            default -> throw new IllegalArgumentException("Unknown instruction: " + line);
        };
    }
}
