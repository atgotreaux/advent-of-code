package com.gotreaux.aoc.puzzles.year2016.day11;

record Isotope(String element, Level generator, Level microchip) {

    boolean isPowered() {
        return generator == microchip;
    }

    Placement placement() {
        return new Placement(generator, microchip);
    }

    Isotope moveTo(ItemType type, Level floor) {
        return switch (type) {
            case GENERATOR -> new Isotope(element, floor, microchip);
            case MICROCHIP -> new Isotope(element, generator, floor);
        };
    }
}
