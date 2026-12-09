package com.gotreaux.aoc.puzzles.year2026.day7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LocationMapTest {

    @ParameterizedTest
    @MethodSource("provideLocateInlineExample")
    void locateInlineExample(String label, Point expected) {
        var instructions =
                Stream.of("X is at 123,456", "Y is -2,+8 from X", "Z is between X and Y")
                        .map(Instruction::of)
                        .toList();
        var locationMap = LocationMap.of(instructions);

        assertEquals(expected, locationMap.locate(label));
    }

    @ParameterizedTest
    @MethodSource("provideLocate")
    void locate(String label, Point expected) {
        var locationMap = exampleLocationMap();

        assertEquals(expected, locationMap.locate(label));
    }

    @ParameterizedTest
    @MethodSource("provideCoupledSystem")
    void locateInCoupledSystem(List<String> lines, String target, Point expected) {
        var instructions = lines.stream().map(Instruction::of).toList();
        var locationMap = LocationMap.of(instructions);

        assertEquals(expected, locationMap.locate(target));
    }

    @Test
    void findReturnsEmptyWhenUnresolved() {
        var locationMap = exampleLocationMap();

        assertEquals(Optional.of(new Point(10185, 13797)), locationMap.find("SHOVEL"));
        assertEquals(Optional.empty(), locationMap.find("G"));
        assertEquals(Optional.empty(), locationMap.find("X"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"G", "H", "UNKNOWN"})
    void throwsIfLocationCannotBeResolved(String label) {
        var locationMap = exampleLocationMap();

        assertThrows(NoSuchElementException.class, () -> locationMap.locate(label));
    }

    @Test
    void throwsIfInconsistentInstructions() {
        var instructions =
                Stream.of("A is at 10606,13707", "A is at 9960,13817")
                        .map(Instruction::of)
                        .toList();

        assertThrows(IllegalStateException.class, () -> LocationMap.of(instructions));
    }

    private static Stream<Arguments> provideLocateInlineExample() {
        return Stream.of(
                Arguments.of("X", new Point(123, 456)),
                Arguments.of("Y", new Point(121, 464)),
                Arguments.of("Z", new Point(122, 460)));
    }

    private static Stream<Arguments> provideLocate() {
        return Stream.of(
                Arguments.of("A", new Point(10606, 13707)),
                Arguments.of("B", new Point(10623, 13546)),
                Arguments.of("C", new Point(10410, 13777)),
                Arguments.of("D", new Point(10501, 13717)),
                Arguments.of("E", new Point(10379, 13888)),
                Arguments.of("F", new Point(9960, 13817)),
                Arguments.of("SHOVEL", new Point(10185, 13797)));
    }

    private static Stream<Arguments> provideCoupledSystem() {
        return Stream.of(
                Arguments.of(
                        List.of("X is at 123,456", "Z is at 122,460", "Z is between X and Y"),
                        "Y",
                        new Point(121, 464)),
                Arguments.of(
                        List.of(
                                "X is between C and D",
                                "C is +17,-161 from G",
                                "D is +17,-161 from H",
                                "A is between G and H",
                                "A is at 10606,13707"),
                        "X",
                        new Point(10623, 13546)));
    }

    private static LocationMap exampleLocationMap() {
        InputReader inputReader = new ResourceInputReader<>(LavaFlowsPuzzle.class);
        var instructions = inputReader.getInputStream().map(Instruction::of).toList();
        return LocationMap.of(instructions);
    }
}
