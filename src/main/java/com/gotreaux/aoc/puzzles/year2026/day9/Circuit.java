package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.graph.BFS;
import com.gotreaux.aoc.utils.graph.DisjointSet;
import com.gotreaux.aoc.utils.graph.edge.UnweightedEdge;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.CellValue;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import java.util.Arrays;
import java.util.List;

final class Circuit {

    private static final List<Direction> SIDES = List.copyOf(Direction.cardinal());

    private final List<Cell> traces;
    private final EdgeState[][] edges;
    private final DisjointSet<Cell> components;
    private boolean contradiction;

    private Circuit(List<Cell> traces, EdgeState[][] edges, DisjointSet<Cell> components) {
        this.traces = traces;
        this.edges = edges;
        this.components = components;
    }

    static Circuit of(Matrix<Character> board) {
        var traces =
                board.stream()
                        .filter(cv -> !Trace.OBSTRUCTION.getLabel().equals(cv.value()))
                        .map(CellValue::cell)
                        .toList();

        var circuit =
                new Circuit(
                        traces,
                        borderedEdges(board.getRowCount(), board.getColCount()),
                        new DisjointSet<>(traces));

        board.forEach(circuit::place);

        return circuit;
    }

    private static EdgeState[][] borderedEdges(int rows, int cols) {
        var edges = new EdgeState[2 * rows + 1][2 * cols + 1];

        for (var row : edges) {
            Arrays.fill(row, EdgeState.UNKNOWN);
            row[0] = EdgeState.BLOCKED;
            row[row.length - 1] = EdgeState.BLOCKED;
        }
        Arrays.fill(edges[0], EdgeState.BLOCKED);
        Arrays.fill(edges[edges.length - 1], EdgeState.BLOCKED);

        return edges;
    }

    private void place(CellValue<Character> cv) {
        var trace = EnumUtils.of(Trace.class, cv.value());
        if (trace != Trace.DAMAGED) {
            for (var side : SIDES) {
                setEdge(
                        cv.cell(),
                        side,
                        trace.connects(side) ? EdgeState.CONNECTED : EdgeState.BLOCKED);
            }
        }
    }

    List<Cell> getTraces() {
        return traces;
    }

    boolean hasContradiction() {
        return contradiction;
    }

    List<Direction> getSides(Cell cell, EdgeState state) {
        return SIDES.stream().filter(side -> getEdge(cell, side) == state).toList();
    }

    void setEdge(Cell cell, Direction side, EdgeState state) {
        var position = edgePosition(cell, side);
        var current = edges[position.row()][position.col()];
        if (current != EdgeState.UNKNOWN) {
            contradiction |= current != state;
            return;
        }

        edges[position.row()][position.col()] = state;
        if (state == EdgeState.CONNECTED) {
            contradiction |= closesSubLoop(cell, side);
            components.union(new UnweightedEdge<>(cell, cell.move(side)));
        }
    }

    boolean closesSubLoop(Cell cell, Direction side) {
        return components.connected(cell, cell.move(side))
                && components.getRank(cell) < traces.size();
    }

    boolean allTracesReachable() {
        return traces.isEmpty()
                || new BFS<>(this::openNeighbors).getDistances(traces.getFirst()).size()
                        == traces.size();
    }

    private List<Cell> openNeighbors(Cell cell) {
        return SIDES.stream()
                .filter(side -> getEdge(cell, side) != EdgeState.BLOCKED)
                .map(cell::move)
                .toList();
    }

    private EdgeState getEdge(Cell cell, Direction side) {
        var position = edgePosition(cell, side);
        return edges[position.row()][position.col()];
    }

    private static Cell edgePosition(Cell cell, Direction side) {
        return new Cell(2 * cell.row() + 1, 2 * cell.col() + 1).move(side);
    }

    Circuit copy() {
        var edgesCopy = Arrays.stream(edges).map(EdgeState[]::clone).toArray(EdgeState[][]::new);
        return new Circuit(traces, edgesCopy, components.copy());
    }

    Matrix<Character> toMatrix(Matrix<Character> board) {
        var result = board.copy();

        traces.forEach(cell ->
                result.set(
                        cell,
                        Trace.deduce(
                                        getSides(cell, EdgeState.CONNECTED),
                                        getSides(cell, EdgeState.BLOCKED))
                                .getLabel()));

        return result;
    }
}
