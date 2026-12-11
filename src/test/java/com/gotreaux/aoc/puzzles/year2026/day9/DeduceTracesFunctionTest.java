package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DeduceTracesFunctionTest {

    @ParameterizedTest
    @MethodSource("provideApply")
    void apply(String inputFile, List<String> expectedLines) {
        InputReader inputReader = new ResourceInputReader<>(PeacefulParlorPuzzle.class, inputFile);
        var matrix = new Matrix<>(inputReader.getInputList(), new CharMatrixProvider());

        Function<Matrix<Character>, Matrix<Character>> deduceTraces = new DeduceTracesFunction();
        var next = deduceTraces.apply(matrix);

        var expected = new Matrix<>(expectedLines, new CharMatrixProvider());
        assertEquals(expected, next);
    }

    private static Stream<Arguments> provideApply() {
        return Stream.of(
                Arguments.of(
                        "ExampleOne.txt",
                        List.of("F.7#F7", "L.....", "F..JF.", "L..7..", "F.....", "L.J#LJ")),
                Arguments.of("ExampleTwo.txt", List.of("F-7", "|#|", "L-J")),
                Arguments.of(
                        "ExampleThree.txt",
                        List.of(
                                "F..-.....7",
                                "|||F..|L..",
                                "..||..L-..",
                                "...LJF-..J",
                                "L..7#L..-7",
                                "F...F-..7|",
                                "..7#L..|..",
                                "|.|.......",
                                "..||..---.",
                                "L.....-.-J")));
    }
}
