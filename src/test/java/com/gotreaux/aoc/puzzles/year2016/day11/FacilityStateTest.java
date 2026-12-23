package com.gotreaux.aoc.puzzles.year2016.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

class FacilityStateTest {

    @Test
    void symmetryEquivalence() {
        var eleriumFirst = new Isotope("elerium", Level.FIRST, Level.FIRST);
        var eleriumSecond = new Isotope("elerium", Level.SECOND, Level.SECOND);
        var dilithiumFirst = new Isotope("dilithium", Level.FIRST, Level.FIRST);
        var dilithiumSecond = new Isotope("dilithium", Level.SECOND, Level.SECOND);
        var dilithiumThird = new Isotope("dilithium", Level.THIRD, Level.THIRD);

        var first =
                FacilityState.of(
                        new Facility(
                                Level.FIRST,
                                Map.of("elerium", eleriumSecond, "dilithium", dilithiumFirst)));
        var swapped =
                FacilityState.of(
                        new Facility(
                                Level.FIRST,
                                Map.of("elerium", eleriumFirst, "dilithium", dilithiumSecond)));
        var differentElevator =
                FacilityState.of(
                        new Facility(
                                Level.SECOND,
                                Map.of("elerium", eleriumFirst, "dilithium", dilithiumSecond)));
        var differentPlacements =
                FacilityState.of(
                        new Facility(
                                Level.FIRST,
                                Map.of("elerium", eleriumFirst, "dilithium", dilithiumThird)));

        assertEquals(first, swapped);
        assertEquals(first.hashCode(), swapped.hashCode());
        assertNotEquals(first, differentElevator);
        assertNotEquals(first, differentPlacements);
        assertNotEquals(first, new Object());
    }

    @Test
    void nextStatesDeduplicatesSymmetricMoves() {
        var floor =
                new Floor(
                        Level.FIRST,
                        Set.of("hydrogen", "elerium", "dilithium"),
                        Set.of("hydrogen", "elerium", "dilithium"));
        var state = FacilityState.of(Facility.of(List.of(floor)));

        assertEquals(3, state.nextStates().size());
    }
}
