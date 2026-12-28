package com.gotreaux.aoc.puzzles.year2016.day17;

import com.gotreaux.aoc.utils.cartesian.Point;

record Room(Point position, String path) {

    Room move(Door door) {
        return new Room(door.move(position), path + door.getLabel());
    }
}
