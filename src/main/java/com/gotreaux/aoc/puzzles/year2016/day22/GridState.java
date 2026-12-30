package com.gotreaux.aoc.puzzles.year2016.day22;

import com.gotreaux.aoc.utils.cartesian.CardinalDirection;
import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

record GridState(Point empty, Point goal) {

    List<GridState> nextStates(Set<Point> movable) {
        return Arrays.stream(CardinalDirection.values())
                .map(direction -> empty.move(direction, 1))
                .filter(movable::contains)
                .map(this::moveEmpty)
                .toList();
    }

    private GridState moveEmpty(Point location) {
        return new GridState(location, location.equals(goal) ? empty : goal);
    }
}
