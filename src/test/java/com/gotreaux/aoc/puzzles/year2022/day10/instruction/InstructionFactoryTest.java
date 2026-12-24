package com.gotreaux.aoc.puzzles.year2022.day10.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2022.day10.Register;
import com.gotreaux.aoc.utils.vm.Instruction;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InstructionFactoryTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, List<Instruction<Register>> expected) {
        assertEquals(expected, InstructionFactory.of(line).toList());
    }

    @Test
    void throwsIfUnknownInstruction() {
        assertThrows(IllegalArgumentException.class, () -> InstructionFactory.of("subx 1"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("noop", List.of(new NoOpInstruction())),
                Arguments.of("addx 3", List.of(new NoOpInstruction(), new AddInstruction(3L))),
                Arguments.of("addx -5", List.of(new NoOpInstruction(), new AddInstruction(-5L))));
    }
}
