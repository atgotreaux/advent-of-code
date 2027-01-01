package com.gotreaux.aoc.utils.cartesian;

public record HexPoint(int q, int r) {

    public static final HexPoint ORIGIN = new HexPoint(0, 0);

    public HexPoint move(HexDirection direction) {
        return switch (direction) {
            case NORTH -> new HexPoint(q, r - 1);
            case SOUTH -> new HexPoint(q, r + 1);
            case NORTHEAST -> new HexPoint(q + 1, r - 1);
            case NORTHWEST -> new HexPoint(q - 1, r);
            case SOUTHEAST -> new HexPoint(q + 1, r);
            case SOUTHWEST -> new HexPoint(q - 1, r + 1);
        };
    }

    public int distance(HexPoint other) {
        var dq = q - other.q();
        var dr = r - other.r();

        return Math.max(Math.abs(dq + dr), Math.max(Math.abs(dq), Math.abs(dr)));
    }
}
