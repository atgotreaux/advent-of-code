package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.range.Range;
import java.util.List;
import java.util.function.LongUnaryOperator;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class InstructionTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Instruction expected) {
        assertEquals(expected, Instruction.of(line));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "",
                "acc = 5",
                "acc = acc - 3",
                "acc = acc + 3 if acc == 10",
                "acc = acc + 3 if x < 10"
            })
    void throwsIfInvalidInstruction(CharSequence line) {
        assertThrows(IllegalArgumentException.class, () -> Instruction.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideApplyAsLong")
    void applyAsLong(LongUnaryOperator instruction, long acc, long expected) {
        assertEquals(expected, instruction.applyAsLong(acc));
    }

    @ParameterizedTest
    @MethodSource("providePreimage")
    void preimage(Instruction instruction, Range outputs, List<Range> expected) {
        assertEquals(expected, instruction.preimage(outputs));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("acc = acc + 513", new Instruction(Operation.ADD, 513L, null)),
                Arguments.of("acc = acc + -359", new Instruction(Operation.ADD, -359L, null)),
                Arguments.of(
                        "acc = acc + -99453706480607",
                        new Instruction(Operation.ADD, -99453706480607L, null)),
                Arguments.of(
                        "acc = 1538 - acc", new Instruction(Operation.SUBTRACT_FROM, 1538L, null)),
                Arguments.of(
                        "acc = acc + 48 if acc < 460",
                        new Instruction(
                                Operation.ADD, 48L, new Condition(Comparison.LESS_THAN, 460L))),
                Arguments.of(
                        "acc = acc + -8 if acc > 1554",
                        new Instruction(
                                Operation.ADD, -8L, new Condition(Comparison.GREATER_THAN, 1554L))),
                Arguments.of(
                        "acc = 2109 - acc if acc > 1055",
                        new Instruction(
                                Operation.SUBTRACT_FROM,
                                2109L,
                                new Condition(Comparison.GREATER_THAN, 1055L))),
                Arguments.of(
                        "acc = -10 - acc if acc < -5",
                        new Instruction(
                                Operation.SUBTRACT_FROM,
                                -10L,
                                new Condition(Comparison.LESS_THAN, -5L))));
    }

    private static Stream<Arguments> provideApplyAsLong() {
        return Stream.of(
                Arguments.of(new Instruction(Operation.ADD, -3L, null), 11L, 8L),
                Arguments.of(new Instruction(Operation.SUBTRACT_FROM, 93L, null), 8L, 85L),
                Arguments.of(
                        new Instruction(
                                Operation.ADD, 10L, new Condition(Comparison.LESS_THAN, 100L)),
                        90L,
                        100L),
                Arguments.of(
                        new Instruction(
                                Operation.ADD, 10L, new Condition(Comparison.LESS_THAN, 100L)),
                        100L,
                        100L));
    }

    private static Stream<Arguments> providePreimage() {
        return Stream.of(
                Arguments.of(
                        new Instruction(Operation.ADD, 10L, null),
                        new Range(20L, 30L),
                        List.of(new Range(10L, 20L))),
                Arguments.of(
                        new Instruction(Operation.SUBTRACT_FROM, 100L, null),
                        new Range(20L, 30L),
                        List.of(new Range(70L, 80L))),
                Arguments.of(
                        new Instruction(
                                Operation.ADD, 10L, new Condition(Comparison.LESS_THAN, 100L)),
                        new Range(95L, 105L),
                        List.of(new Range(85L, 95L), new Range(100L, 105L))),
                Arguments.of(
                        new Instruction(
                                Operation.ADD, 10L, new Condition(Comparison.LESS_THAN, 100L)),
                        new Range(50L, 60L),
                        List.of(new Range(40L, 50L))),
                Arguments.of(
                        new Instruction(
                                Operation.ADD, 10L, new Condition(Comparison.LESS_THAN, 100L)),
                        new Range(120L, 130L),
                        List.of(new Range(120L, 130L))),
                Arguments.of(
                        new Instruction(
                                Operation.SUBTRACT_FROM,
                                200L,
                                new Condition(Comparison.GREATER_THAN, 100L)),
                        new Range(80L, 95L),
                        List.of(new Range(105L, 120L), new Range(80L, 95L))));
    }
}
