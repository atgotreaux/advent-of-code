package com.gotreaux.aoc.puzzles.year2015.day24;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SleighTest {

    @Test
    void throwsIfNonPositiveWeight() {
        assertThrows(IllegalArgumentException.class, () -> new Sleigh(List.of(1, 2, 3, -1)));
    }

    @Test
    void throwsIfGroupCountNotDivisible() {
        InputReader inputReader = new ResourceInputReader<>(HangsBalancePuzzle.class);

        var packages = inputReader.getInputStream().map(Integer::parseInt).toList();

        var sleigh = new Sleigh(packages);

        assertThrows(IllegalArgumentException.class, () -> sleigh.idealQuantumEntanglement(7));
    }

    @ParameterizedTest
    @MethodSource("provideIdealQuantumEntanglement")
    void idealQuantumEntanglement(int groupCount, long expectedQuantumEntanglement) {
        InputReader inputReader = new ResourceInputReader<>(HangsBalancePuzzle.class);

        var packages = inputReader.getInputStream().map(Integer::parseInt).toList();

        var sleigh = new Sleigh(packages);

        assertEquals(expectedQuantumEntanglement, sleigh.idealQuantumEntanglement(groupCount));
    }

    @ParameterizedTest
    @MethodSource("provideQuantumEntanglement")
    void quantumEntanglement(Collection<Integer> group, long expectedQuantumEntanglement) {
        assertEquals(expectedQuantumEntanglement, Sleigh.quantumEntanglement(group));
    }

    private static Stream<Arguments> provideIdealQuantumEntanglement() {
        return Stream.of(Arguments.of(3, 99L), Arguments.of(4, 44L));
    }

    private static Stream<Arguments> provideQuantumEntanglement() {
        return Stream.of(
                Arguments.of(List.of(11, 9), 99L),
                Arguments.of(List.of(10, 9, 1), 90L),
                Arguments.of(List.of(9, 8, 3), 216L),
                Arguments.of(List.of(7, 5, 4, 3, 1), 420L));
    }
}
