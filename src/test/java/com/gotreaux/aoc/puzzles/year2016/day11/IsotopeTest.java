package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IsotopeTest {

    @ParameterizedTest
    @MethodSource("provideIsPowered")
    void isPowered(Isotope isotope, boolean expected) {
        assertEquals(expected, isotope.isPowered());
    }

    @Test
    void placement() {
        var isotope = new Isotope("hydrogen", Level.SECOND, Level.THIRD);

        assertEquals(new Placement(Level.SECOND, Level.THIRD), isotope.placement());
    }

    @ParameterizedTest
    @MethodSource("provideMoveTo")
    void moveTo(Isotope isotope, ItemType type, Level floor, Isotope expected) {
        assertEquals(expected, isotope.moveTo(type, floor));
    }

    private static Stream<Arguments> provideIsPowered() {
        return Stream.of(
                Arguments.of(new Isotope("hydrogen", Level.FIRST, Level.FIRST), true),
                Arguments.of(new Isotope("hydrogen", Level.SECOND, Level.FIRST), false));
    }

    private static Stream<Arguments> provideMoveTo() {
        var isotope = new Isotope("hydrogen", Level.SECOND, Level.THIRD);
        var movedGenerator = new Isotope("hydrogen", Level.FOURTH, Level.THIRD);
        var movedMicrochip = new Isotope("hydrogen", Level.SECOND, Level.FIRST);
        return Stream.of(
                Arguments.of(isotope, ItemType.GENERATOR, Level.FOURTH, movedGenerator),
                Arguments.of(isotope, ItemType.MICROCHIP, Level.FIRST, movedMicrochip));
    }
}
