package com.gotreaux.aoc.puzzles.year2026.day6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LightingGridTest {

    @Test
    void throwsIfEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new LightingGrid(Map.of()));
    }

    @Test
    void getMiddleLightId() {
        var lightingGrid = exampleGrid();

        assertEquals(6, lightingGrid.getMiddleLightId());
        assertTrue(lightingGrid.containsLight(7));
        assertFalse(lightingGrid.containsLight(2026));
    }

    @Test
    void orientThrowsIfAnchorsEmpty() {
        var lightingGrid = exampleGrid();

        assertThrows(IllegalArgumentException.class, () -> lightingGrid.orient(Map.of()));
    }

    @ParameterizedTest
    @MethodSource("provideOrient")
    void orient(Map<Integer, Point> anchors, int targetLightId, Point expected) {
        var orientedGrid = exampleGrid().orient(anchors);

        assertEquals(6, orientedGrid.getMiddleLightId());
        assertEquals(expected, orientedGrid.getPosition(targetLightId));
    }

    private static Stream<Arguments> provideOrient() {
        return Stream.of(
                Arguments.of(
                        Map.of(
                                1, new Point(11, 20),
                                2, new Point(10, 22),
                                3, new Point(12, 20)),
                        7,
                        new Point(12, 22)),
                Arguments.of(
                        Map.of(
                                1, new Point(5, 9),
                                2, new Point(7, 10),
                                3, new Point(5, 8)),
                        7,
                        new Point(7, 8)),
                Arguments.of(
                        Map.of(
                                1, new Point(99, -50),
                                2, new Point(100, -48),
                                3, new Point(98, -50)),
                        7,
                        new Point(98, -48)),
                Arguments.of(
                        Map.of(
                                1, new Point(9, 20),
                                2, new Point(10, 18),
                                3, new Point(8, 20)),
                        7,
                        new Point(8, 18)),
                Arguments.of(
                        Map.of(
                                1, new Point(9, 20),
                                2, new Point(10, 18),
                                3, new Point(8, 20)),
                        6,
                        new Point(9, 19)));
    }

    private static LightingGrid exampleGrid() {
        InputReader inputReader = new ResourceInputReader<>(ObscuredAirfieldPuzzle.class);
        var lights = inputReader.getInputStream().map(Light::of).toList();
        return LightingGrid.of(lights);
    }
}
