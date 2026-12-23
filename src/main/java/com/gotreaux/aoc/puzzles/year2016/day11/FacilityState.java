package com.gotreaux.aoc.puzzles.year2016.day11;

import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

final class FacilityState {

    static FacilityState of(Facility facility) {
        var placements =
                facility.isotopes().values().stream().map(Isotope::placement).sorted().toList();

        return new FacilityState(facility, placements);
    }

    private final Facility facility;
    private final List<Placement> placements;

    private FacilityState(Facility facility, List<Placement> placements) {
        this.facility = facility;
        this.placements = placements;
    }

    private Facility getFacility() {
        return facility;
    }

    private List<Placement> getPlacements() {
        return placements;
    }

    List<FacilityState> nextStates() {
        return facility.nextFacilities().stream().map(FacilityState::of).distinct().toList();
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        return obj instanceof FacilityState other
                && facility.elevator() == other.getFacility().elevator()
                && placements.equals(other.getPlacements());
    }

    @Override
    public int hashCode() {
        return Objects.hash(facility.elevator(), placements);
    }
}
