package com.gotreaux.aoc.puzzles.year2016.day11;

import com.gotreaux.aoc.utils.graph.BFS;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

record Facility(Level elevator, Map<String, Isotope> isotopes) {

    private static final int ELEVATOR_CAPACITY = 2;

    static Facility of(Iterable<Floor> floors) {
        Map<String, Level> generators = new HashMap<>();
        Map<String, Level> microchips = new HashMap<>();

        for (var floor : floors) {
            var level = floor.level();
            floor.generators().forEach(element -> generators.put(element, level));
            floor.microchips().forEach(element -> microchips.put(element, level));
        }

        if (!generators.keySet().equals(microchips.keySet())) {
            throw new IllegalArgumentException("Mismatched generators and microchips");
        }

        var isotopes =
                generators.entrySet().stream()
                        .collect(
                                Collectors.toMap(
                                        Map.Entry::getKey,
                                        e ->
                                                new Isotope(
                                                        e.getKey(),
                                                        e.getValue(),
                                                        microchips.get(e.getKey()))));

        return new Facility(Level.FIRST, isotopes);
    }

    int minimumSteps() {
        var assembledIsotopes =
                isotopes.keySet().stream()
                        .collect(
                                Collectors.toMap(
                                        Function.identity(),
                                        e -> new Isotope(e, Level.FOURTH, Level.FOURTH)));

        var assembledFacility = new Facility(Level.FOURTH, assembledIsotopes);

        return new BFS<>(FacilityState::nextStates)
                .getDistance(FacilityState.of(this), FacilityState.of(assembledFacility));
    }

    List<Facility> nextFacilities() {
        var items = availableItems();
        Collection<Facility> next = new ArrayList<>();

        for (var destination : elevator.adjacent()) {
            for (var first = 0; first < items.size(); first++) {
                var firstItem = items.get(first);
                tryMove(destination, firstItem).ifPresent(next::add);
                for (var second = first + 1; second < items.size(); second++) {
                    tryMove(destination, firstItem, items.get(second)).ifPresent(next::add);
                }
            }
        }

        return List.copyOf(next);
    }

    private List<Item> availableItems() {
        Collection<Item> items = new ArrayList<>();
        Map<Placement, Integer> counts = new HashMap<>();

        for (var isotope : isotopes.values()) {
            if (counts.merge(isotope.placement(), 1, Integer::sum) > ELEVATOR_CAPACITY) {
                continue;
            }
            if (isotope.generator() == elevator) {
                items.add(new Item(isotope.element(), ItemType.GENERATOR));
            }
            if (isotope.microchip() == elevator) {
                items.add(new Item(isotope.element(), ItemType.MICROCHIP));
            }
        }

        return List.copyOf(items);
    }

    private Optional<Facility> tryMove(Level destination, Item... load) {
        Map<String, Isotope> moved = new HashMap<>(isotopes);

        for (var item : load) {
            var element = item.element();
            var isotope = moved.get(element).moveTo(item.type(), destination);
            moved.put(element, isotope);
        }

        return isSafe(moved.values())
                ? Optional.of(new Facility(destination, moved))
                : Optional.empty();
    }

    static boolean isSafe(Collection<Isotope> isotopes) {
        Set<Level> generatorLevels =
                isotopes.stream()
                        .map(Isotope::generator)
                        .collect(Collectors.toCollection(() -> EnumSet.noneOf(Level.class)));

        return isotopes.stream()
                .noneMatch(isotope ->
                        !isotope.isPowered() && generatorLevels.contains(isotope.microchip()));
    }
}
