package com.gotreaux.aoc.puzzles.year2017.day13;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LayerTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Layer expected) {
        assertEquals(expected, Layer.of(line));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "0", "0: ", "0: a", "0: 3: 4", "-1: 3", "0: 0"})
    void throwsOnInvalidLayer(String line) {
        assertThrows(IllegalArgumentException.class, () -> Layer.of(line));
    }

    @ParameterizedTest
    @MethodSource("provideCatchesPacket")
    void catchesPacket(Layer layer, int delay, boolean expected) {
        assertEquals(expected, layer.catchesPacket(delay));
    }

    @ParameterizedTest
    @MethodSource("provideSeverity")
    void severity(Layer layer, int expected) {
        assertEquals(expected, layer.severity());
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("0: 3", new Layer(0, 3)), Arguments.of("6: 4", new Layer(6, 4)));
    }

    private static Stream<Arguments> provideCatchesPacket() {
        return Stream.of(
                Arguments.of(new Layer(0, 3), 0, true),
                Arguments.of(new Layer(6, 4), 0, true),
                Arguments.of(new Layer(4, 3), 0, true),
                Arguments.of(new Layer(5, 1), 0, true),
                Arguments.of(new Layer(1, 2), 0, false),
                Arguments.of(new Layer(4, 4), 0, false),
                Arguments.of(new Layer(2, 3), 0, false),
                Arguments.of(new Layer(3, 3), 0, false),
                Arguments.of(new Layer(0, 3), 4, true),
                Arguments.of(new Layer(1, 2), 1, true),
                Arguments.of(new Layer(4, 4), 2, true),
                Arguments.of(new Layer(5, 1), 10, true),
                Arguments.of(new Layer(0, 3), 10, false),
                Arguments.of(new Layer(1, 2), 10, false),
                Arguments.of(new Layer(4, 4), 10, false),
                Arguments.of(new Layer(6, 4), 10, false));
    }

    private static Stream<Arguments> provideSeverity() {
        return Stream.of(Arguments.of(new Layer(0, 3), 0), Arguments.of(new Layer(6, 4), 24));
    }
}
