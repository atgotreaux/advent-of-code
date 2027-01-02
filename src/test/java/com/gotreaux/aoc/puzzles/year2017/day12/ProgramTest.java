package com.gotreaux.aoc.puzzles.year2017.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.graph.edge.UnweightedEdge;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class ProgramTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Program expected) {
        assertEquals(expected, Program.of(line));
    }

    @ParameterizedTest
    @ValueSource(strings = {"2", "2 <-> ", "2 <-> a"})
    void throwsOnInvalidProgram(String line) {
        assertThrows(IllegalArgumentException.class, () -> Program.of(line));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("1 <-> 1", new Program(1, List.of(new UnweightedEdge<>(1, 1)))),
                Arguments.of(
                        "2 <-> 0, 3, 4",
                        new Program(
                                2,
                                List.of(
                                        new UnweightedEdge<>(2, 0),
                                        new UnweightedEdge<>(2, 3),
                                        new UnweightedEdge<>(2, 4)))));
    }
}
