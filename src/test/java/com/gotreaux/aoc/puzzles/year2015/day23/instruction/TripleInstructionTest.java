package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class TripleInstructionTest {

    @Test
    void throwsIfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> TripleInstruction.of("tpl a b"));
    }

    @Test
    void throwsIfInvalidLabel() {
        assertThrows(IllegalArgumentException.class, () -> TripleInstruction.of("inc a"));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 9, 27})
    void advance(int instructionIndex) {
        Instruction instruction = new TripleInstruction("a");
        var registers = Map.of("a", 0);

        assertEquals(instructionIndex + 1, instruction.advance(instructionIndex, registers));
    }

    @ParameterizedTest
    @MethodSource("provideExecute")
    void execute(int initialValue, int expectedValue) {
        Instruction instruction = new TripleInstruction("a");

        var registers = Map.of("a", initialValue, "b", 200);

        var result = instruction.execute(registers);

        assertEquals(Map.of("a", expectedValue, "b", 200), result);
    }

    private static Stream<Arguments> provideExecute() {
        return Stream.of(
                Arguments.of(4, 12),
                Arguments.of(10, 30),
                Arguments.of(15, 45),
                Arguments.of(20, 60));
    }
}
