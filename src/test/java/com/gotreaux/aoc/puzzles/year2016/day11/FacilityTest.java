package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FacilityTest {

    @ParameterizedTest
    @MethodSource("provideThrowsIfInvalidFloors")
    void throwsIfInvalidFloors(Iterable<Floor> floors) {
        assertThrows(IllegalArgumentException.class, () -> Facility.of(floors));
    }

    @ParameterizedTest
    @MethodSource("provideIsSafe")
    void isSafe(Collection<Isotope> isotopes, boolean expected) {
        assertEquals(expected, Facility.isSafe(isotopes));
    }

    @ParameterizedTest
    @MethodSource("provideNextFacilitiesAtBoundaries")
    void nextFacilitiesAtBoundaries(Level startFloor, Level expectedDestination) {
        var isotope = new Isotope("hydrogen", startFloor, startFloor);
        var facility = new Facility(startFloor, Map.of("hydrogen", isotope));

        var next = facility.nextFacilities();

        assertFalse(next.isEmpty());
        assertTrue(
                next.stream().allMatch(candidate -> candidate.elevator() == expectedDestination));
    }

    @Test
    void nextFacilitiesCapsSymmetricPlacements() {
        var floor =
                new Floor(
                        Level.FIRST,
                        Set.of("hydrogen", "elerium", "dilithium"),
                        Set.of("hydrogen", "elerium", "dilithium"));
        var facility = Facility.of(List.of(floor));

        assertEquals(5, facility.nextFacilities().size());
    }

    @Test
    void unreachableGoalReturnsNegativeOne() {
        InputReader inputReader =
                new ResourceInputReader<>(RadioisotopeThermoelectricGeneratorsPuzzle.class);
        var unlistedParts =
                new Floor(
                        Level.FIRST,
                        Set.of("elerium", "dilithium"),
                        Set.of("elerium", "dilithium"));
        var floors =
                inputReader
                        .getInputStream()
                        .map(Floor::of)
                        .map(floor ->
                                floor.level() == unlistedParts.level()
                                        ? floor.merge(unlistedParts)
                                        : floor)
                        .toList();
        var facility = Facility.of(floors);

        assertEquals(-1, facility.minimumSteps());
    }

    @Test
    void alreadyAssembledNeedsZeroSteps() {
        var isotope = new Isotope("hydrogen", Level.FOURTH, Level.FOURTH);
        var facility = new Facility(Level.FOURTH, Map.of("hydrogen", isotope));

        assertEquals(0, facility.minimumSteps());
    }

    private static Stream<Arguments> provideThrowsIfInvalidFloors() {
        return Stream.of(
                Arguments.of(List.of(new Floor(Level.FIRST, Set.of("hydrogen"), Set.of()))),
                Arguments.of(List.of(new Floor(Level.FIRST, Set.of(), Set.of("hydrogen")))));
    }

    private static Stream<Arguments> provideIsSafe() {
        var poweredWithOtherGenerator =
                List.of(
                        new Isotope("hydrogen", Level.SECOND, Level.SECOND),
                        new Isotope("lithium", Level.SECOND, Level.FIRST));
        var unpoweredWithGenerator =
                List.of(
                        new Isotope("hydrogen", Level.SECOND, Level.FIRST),
                        new Isotope("lithium", Level.FIRST, Level.FIRST));
        var chipsAlone =
                List.of(
                        new Isotope("hydrogen", Level.SECOND, Level.FIRST),
                        new Isotope("lithium", Level.THIRD, Level.FIRST));
        return Stream.of(
                Arguments.of(poweredWithOtherGenerator, true),
                Arguments.of(unpoweredWithGenerator, false),
                Arguments.of(chipsAlone, true));
    }

    private static Stream<Arguments> provideNextFacilitiesAtBoundaries() {
        return Stream.of(
                Arguments.of(Level.FIRST, Level.SECOND), Arguments.of(Level.FOURTH, Level.THIRD));
    }
}
