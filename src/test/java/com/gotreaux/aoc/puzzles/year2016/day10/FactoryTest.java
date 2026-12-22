package com.gotreaux.aoc.puzzles.year2016.day10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FactoryTest {

    private Factory factory;

    @BeforeEach
    void setUp() {
        InputReader inputReader = new ResourceInputReader<>(BalanceBotsPuzzle.class);

        factory = Factory.of(inputReader.getInputList());
    }

    @Test
    void throwsIfInvalidInstruction() {
        var instructions = List.of("x");

        assertThrows(IllegalArgumentException.class, () -> Factory.of(instructions));
    }

    @Test
    void of() {
        var expected =
                new Factory(
                        Map.of(
                                2, new Instruction(2, bot(1), bot(0)),
                                1, new Instruction(1, output(1), bot(0)),
                                0, new Instruction(0, output(2), output(0))),
                        List.of(
                                new Delivery(bot(2), 5),
                                new Delivery(bot(1), 3),
                                new Delivery(bot(2), 2)));

        assertEquals(expected, factory);
    }

    @Test
    void throwsIfMissingRule() {
        var instructions = List.of("value 5 goes to bot 2", "value 2 goes to bot 2");

        var missingRuleFactory = Factory.of(instructions);

        assertThrows(IllegalStateException.class, missingRuleFactory::run);
    }

    @ParameterizedTest
    @MethodSource("provideGetComparisonId")
    void getComparisonId(int first, int second, int expectedBot) {
        var results = factory.run();

        assertEquals(expectedBot, results.getComparisonId(first, second));
    }

    @Test
    void throwsIfInvalidComparison() {
        var results = factory.run();

        assertThrows(NoSuchElementException.class, () -> results.getComparisonId(61, 17));
    }

    @ParameterizedTest
    @MethodSource("provideGetOutput")
    void getOutput(int bin, int expectedChip) {
        var results = factory.run();

        assertEquals(expectedChip, results.getOutput(bin));
    }

    @Test
    void throwsIfInvalidOutput() {
        var results = factory.run();

        assertThrows(NoSuchElementException.class, () -> results.getOutput(3));
    }

    private static Stream<Arguments> provideGetComparisonId() {
        return Stream.of(
                Arguments.of(5, 2, 2),
                Arguments.of(2, 5, 2),
                Arguments.of(2, 3, 1),
                Arguments.of(3, 5, 0));
    }

    private static Stream<Arguments> provideGetOutput() {
        return Stream.of(Arguments.of(0, 5), Arguments.of(1, 2), Arguments.of(2, 3));
    }

    private static Destination bot(int id) {
        return new Destination(DestinationType.BOT, id);
    }

    private static Destination output(int id) {
        return new Destination(DestinationType.OUTPUT, id);
    }
}
