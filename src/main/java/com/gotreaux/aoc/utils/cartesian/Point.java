package com.gotreaux.aoc.utils.cartesian;

import com.gotreaux.aoc.utils.math.HashUtils;

public record Point(int x, int y) {

    public static final Point ORIGIN = new Point(0, 0);

    public static Point of(String coordinates) {
        var parts = coordinates.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid point format: " + coordinates);
        }

        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    public Point translate(int dx, int dy) {
        return new Point(x + dx, y + dy);
    }

    public Point move(RelativeDirection direction, int units) {
        return switch (direction) {
            case UP -> new Point(x, y + units);
            case DOWN -> new Point(x, y - units);
            case LEFT -> new Point(x - units, y);
            case RIGHT -> new Point(x + units, y);
        };
    }

    public Point move(CardinalDirection direction, int units) {
        return switch (direction) {
            case NORTH -> new Point(x, y + units);
            case SOUTH -> new Point(x, y - units);
            case EAST -> new Point(x + units, y);
            case WEST -> new Point(x - units, y);
        };
    }

    public int manhattanDistance(Point other) {
        return Math.abs(x - other.x()) + Math.abs(y - other.y());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Point point)) {
            return false;
        }

        return x == point.x() && y == point.y();
    }

    @Override
    public int hashCode() {
        return HashUtils.hash(x, y);
    }
}
