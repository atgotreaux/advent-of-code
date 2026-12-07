package com.gotreaux.aoc.puzzles.year2026.day6;

import com.gotreaux.aoc.utils.cartesian.Point;

enum Orientation {
    IDENTITY,
    ROTATE_90,
    ROTATE_180,
    ROTATE_270,
    FLIP_HORIZONTAL,
    FLIP_VERTICAL,
    TRANSPOSE,
    ANTI_TRANSPOSE;

    Point apply(Point point) {
        var x = point.x();
        var y = point.y();

        return switch (this) {
            case IDENTITY -> new Point(x, y);
            case ROTATE_90 -> new Point(y, -x);
            case ROTATE_180 -> new Point(-x, -y);
            case ROTATE_270 -> new Point(-y, x);
            case FLIP_HORIZONTAL -> new Point(-x, y);
            case FLIP_VERTICAL -> new Point(x, -y);
            case TRANSPOSE -> new Point(y, x);
            case ANTI_TRANSPOSE -> new Point(-y, -x);
        };
    }
}
