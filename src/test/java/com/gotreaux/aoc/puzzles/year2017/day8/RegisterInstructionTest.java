package com.gotreaux.aoc.puzzles.year2017.day8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RegisterInstructionTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, RegisterInstruction expected) {
        assertEquals(expected, RegisterInstruction.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideInvalidInstructions")
    void throwsOnInvalidInstruction(String line) {
        assertThrows(IllegalArgumentException.class, () -> RegisterInstruction.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideComparisonOperators")
    void comparisonOperatorsEvaluateConditions(String line, long initialA, long expectedB) {
        var registers = Registers.<String>ofMap();
        registers.set("a", initialA);

        RegisterInstruction.of(line).execute(registers);
        assertEquals(expectedB, registers.get("b"));
    }

    @Test
    void executeIncreaseAndDecrease() {
        var registers = Registers.<String>ofMap();

        RegisterInstruction.of("a inc 5 if a == 0").execute(registers);
        RegisterInstruction.of("a dec 2 if a != 0").execute(registers);

        assertEquals(3L, registers.get("a"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of(
                        "b inc 5 if a > 1",
                        new RegisterInstruction(
                                "b",
                                Operation.INCREASE,
                                5L,
                                new Condition("a", ComparisonOperator.GT, 1L))),
                Arguments.of(
                        "c dec -10 if a >= 1",
                        new RegisterInstruction(
                                "c",
                                Operation.DECREASE,
                                -10L,
                                new Condition("a", ComparisonOperator.GTE, 1L))));
    }

    private static Stream<Arguments> provideInvalidInstructions() {
        return Stream.of(Arguments.of("b inc 5"), Arguments.of("b inc 5 when a > 1"));
    }

    private static Stream<Arguments> provideComparisonOperators() {
        return Stream.of(
                Arguments.of("b inc 1 if a == 5", 5L, 1L),
                Arguments.of("b inc 1 if a == 5", 4L, 0L),
                Arguments.of("b inc 1 if a != 5", 4L, 1L),
                Arguments.of("b inc 1 if a != 5", 5L, 0L),
                Arguments.of("b inc 1 if a < 5", 4L, 1L),
                Arguments.of("b inc 1 if a < 5", 5L, 0L),
                Arguments.of("b inc 1 if a > 5", 6L, 1L),
                Arguments.of("b inc 1 if a > 5", 5L, 0L),
                Arguments.of("b inc 1 if a <= 5", 5L, 1L),
                Arguments.of("b inc 1 if a <= 5", 6L, 0L),
                Arguments.of("b inc 1 if a >= 5", 5L, 1L),
                Arguments.of("b inc 1 if a >= 5", 4L, 0L));
    }
}
