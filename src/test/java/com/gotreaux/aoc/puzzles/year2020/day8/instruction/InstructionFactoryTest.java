package com.gotreaux.aoc.puzzles.year2020.day8.instruction;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2020.day8.Register;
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
        assertThrows(IllegalArgumentException.class, () -> InstructionFactory.of("mov +1"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("acc +1", AccumulateInstruction.class),
                Arguments.of("acc -99", AccumulateInstruction.class),
                Arguments.of("jmp +4", JumpInstruction.class),
                Arguments.of("jmp -3", JumpInstruction.class),
                Arguments.of("nop +0", NoOpInstruction.class));
    }
}
