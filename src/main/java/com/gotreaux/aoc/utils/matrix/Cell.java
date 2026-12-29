package com.gotreaux.aoc.utils.matrix;

import com.gotreaux.aoc.utils.math.HashUtils;

public record Cell(int row, int col) {

    public Cell move(Direction direction) {
        return switch (direction) {
            case NORTH -> new Cell(row - 1, col);
            case SOUTH -> new Cell(row + 1, col);
            case EAST -> new Cell(row, col + 1);
            case WEST -> new Cell(row, col - 1);
            case SOUTHEAST -> new Cell(row + 1, col + 1);
            case SOUTHWEST -> new Cell(row + 1, col - 1);
            case NORTHEAST -> new Cell(row - 1, col + 1);
            case NORTHWEST -> new Cell(row - 1, col - 1);
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Cell cell)) {
            return false;
        }

        return row == cell.row() && col == cell.col();
    }

    @Override
    public int hashCode() {
        return HashUtils.hash(row, col);
    }
}
