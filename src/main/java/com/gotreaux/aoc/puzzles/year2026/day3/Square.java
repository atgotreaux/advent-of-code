package com.gotreaux.aoc.puzzles.year2026.day3;

import com.gotreaux.aoc.utils.matrix.Cell;

record Square(Cell topLeft, Cell topRight, Cell bottomRight, Cell bottomLeft) {

    static Square of(Cell topLeft, Cell topRight) {
        var dRow = topRight.row() - topLeft.row();
        var dCol = topRight.col() - topLeft.col();
        if (dRow < 0 || dCol <= 0) {
            throw new IllegalArgumentException(
                    "Invalid top edge: %s -> %s".formatted(topLeft, topRight));
        }

        var bottomRight = new Cell(topRight.row() + dCol, topRight.col() - dRow);
        var bottomLeft = new Cell(topLeft.row() + dCol, topLeft.col() - dRow);

        return new Square(topLeft, topRight, bottomRight, bottomLeft);
    }

    boolean isGridAligned() {
        return topLeft.row() == topRight.row();
    }
}
