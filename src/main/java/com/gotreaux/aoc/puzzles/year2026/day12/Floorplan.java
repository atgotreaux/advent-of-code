package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.utils.graph.BFS;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.LabeledEnumMatrixProvider;
import java.util.Collection;
import java.util.List;

record Floorplan(Matrix<Tile> tiles) {

    static Floorplan of(List<String> lines) {
        return new Floorplan(new Matrix<>(lines, new LabeledEnumMatrixProvider<>(Tile.class)));
    }

    Deployment deploy() {
        var bfs = new BFS<>(this::openNeighbors);

        return Deployment.of(door -> Doorway.locate(door, tiles.getRowCount()), bfs::getDistances);
    }

    private Collection<Cell> openNeighbors(Cell cell) {
        return Direction.cardinal().stream().map(cell::move).filter(this::isOpen).toList();
    }

    private boolean isOpen(Cell cell) {
        return tiles.isWithinBounds(cell) && tiles.get(cell) == Tile.FLOOR;
    }
}
