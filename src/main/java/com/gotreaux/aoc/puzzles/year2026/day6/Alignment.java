package com.gotreaux.aoc.puzzles.year2026.day6;

import com.gotreaux.aoc.utils.cartesian.Point;

record Alignment(Orientation orientation, int dx, int dy) {

    static Alignment of(Orientation orientation, Point source, Point target) {
        var oriented = orientation.apply(source);
        return new Alignment(orientation, target.x() - oriented.x(), target.y() - oriented.y());
    }

    Point apply(Point point) {
        return orientation.apply(point).translate(dx, dy);
    }
}
