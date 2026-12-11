package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MainboardTest {

    @ParameterizedTest
    @MethodSource("provideDeduceTraces")
    void deduceTraces(String inputFile, List<String> expectedLines) {
        InputReader inputReader = new ResourceInputReader<>(PeacefulParlorPuzzle.class, inputFile);
        var mainboard = Mainboard.of(inputReader.getInputList());

        assertEquals(Mainboard.of(expectedLines), mainboard.deduceTraces());
    }

    @ParameterizedTest
    @MethodSource("provideCloseCircuit")
    void closeCircuit(String inputFile, List<String> expectedLines) {
        InputReader inputReader = new ResourceInputReader<>(PeacefulParlorPuzzle.class, inputFile);
        var mainboard = Mainboard.of(inputReader.getInputList());

        assertEquals(Mainboard.of(expectedLines), mainboard.closeCircuit());
    }

    private static Stream<Arguments> provideDeduceTraces() {
        return Stream.of(
                Arguments.of(
                        "ExampleOne.txt",
                        List.of("F-7#F7", "L.....", "F..JF.", "L..7..", "F.....", "L-J#LJ")),
                Arguments.of("ExampleTwo.txt", List.of("F-7", "|#|", "L-J")),
                Arguments.of(
                        "ExampleThree.txt",
                        List.of(
                                "F7F-.....7",
                                "|||F..|L..",
                                "..||FJL-..",
                                "...LJF-..J",
                                "L..7#L..-7",
                                "F..JF-.F7|",
                                "|F7#L..|||",
                                "|||F...JLJ",
                                "||||..---7",
                                "LJLJL----J")));
    }

    private static Stream<Arguments> provideCloseCircuit() {
        return Stream.of(
                Arguments.of(
                        "ExampleOne.txt",
                        List.of("F-7#F7", "L7|FJ|", "FJLJFJ", "L7F7L7", "FJ|L7|", "L-J#LJ")),
                Arguments.of("ExampleTwo.txt", List.of("F-7", "|#|", "L-J")),
                Arguments.of(
                        "ExampleThree.txt",
                        List.of(
                                "F7F-7F7F-7",
                                "|||FJ||L7|",
                                "||||FJL-J|",
                                "|LJLJF---J",
                                "L--7#L---7",
                                "F--JF-7F7|",
                                "|F7#L7||||",
                                "|||F7|LJLJ",
                                "|||||L---7",
                                "LJLJL----J")));
    }
}
