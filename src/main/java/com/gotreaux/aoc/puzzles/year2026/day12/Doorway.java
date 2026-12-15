package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;

record Doorway(Cell room, Direction door) {

    static Doorway of(Direction door, int size) {
        return new Doorway(locate(door, size), door);
    }

    static Cell locate(Direction door, int size) {
        var middle = size / 2;
        var cell = new Cell(middle, middle);
        for (var step = 0; step < middle; step++) {
            cell = cell.move(door);
        }
        return cell;
    }

    Doorway through(Direction exit) {
        return new Doorway(room, exit);
    }

    Doorway adjoining() {
        return new Doorway(room.move(door), door.opposite());
    }
}
