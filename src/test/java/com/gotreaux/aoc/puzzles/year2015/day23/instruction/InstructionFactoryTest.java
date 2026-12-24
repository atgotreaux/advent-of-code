package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2015.day23.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InstructionFactoryTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Class<? extends Instruction<Register>> expectedClass) {
        var instruction = InstructionFactory.of(line);

        assertInstanceOf(expectedClass, instruction);
    }

    @Test
    void throwsIfUnknownInstruction() {
        assertThrows(IllegalArgumentException.class, () -> InstructionFactory.of("nop a"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("hlf a", HalfInstruction.class),
                Arguments.of("tpl a", TripleInstruction.class),
                Arguments.of("inc a", IncrementInstruction.class),
                Arguments.of("jmp +1", JumpInstruction.class),
                Arguments.of("jie a, +1", JumpIfEvenInstruction.class),
                Arguments.of("jio a, +1", JumpIfOneInstruction.class));
    }
}
