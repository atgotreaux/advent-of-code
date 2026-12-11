package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CircuitSolverTest {

    @Test
    void solveWithBacktracking() {
        var matrix =
                new Matrix<>(List.of("....", "....", "....", "...."), new CharMatrixProvider());

        var solved = CircuitSolver.solve(matrix);

        var expected =
                new Matrix<>(List.of("F7F7", "||||", "|LJ|", "L--J"), new CharMatrixProvider());
        assertEquals(expected, solved);
    }

    @ParameterizedTest
    @MethodSource("provideUnsolvable")
    void solveThrowsWhenUnsolvable(List<String> lines) {
        var matrix = new Matrix<>(lines, new CharMatrixProvider());

        assertThrows(IllegalStateException.class, () -> CircuitSolver.solve(matrix));
    }

    private static Stream<Arguments> provideUnsolvable() {
        return Stream.of(
                Arguments.of(List.of("-")),
                Arguments.of(List.of("F#", "L.")),
                Arguments.of(List.of("F7#F7", "LJ#LJ")),
                Arguments.of(List.of("......", "......", ".#....", "....#.", "......", "......")));
    }
}
