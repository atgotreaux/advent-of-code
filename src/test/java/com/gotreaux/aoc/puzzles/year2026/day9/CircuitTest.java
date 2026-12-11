package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import org.junit.jupiter.api.Test;

class CircuitTest {

    @Test
    void ofPlacesKnownTracesAndBorders() {
        var board = new Matrix<>(List.of("F.", ".."), new CharMatrixProvider());
        var circuit = Circuit.of(board);

        assertFalse(circuit.hasContradiction());
        assertEquals(4, circuit.getTraces().size());
        assertEquals(
                List.of(Direction.SOUTH, Direction.EAST),
                circuit.getSides(new Cell(0, 0), EdgeState.CONNECTED));
        assertEquals(
                List.of(Direction.NORTH, Direction.WEST),
                circuit.getSides(new Cell(0, 0), EdgeState.BLOCKED));
        assertEquals(List.of(Direction.SOUTH), circuit.getSides(new Cell(0, 1), EdgeState.UNKNOWN));
    }

    @Test
    void setEdgeFlagsContradictionOnConflict() {
        var board = new Matrix<>(List.of("..", ".."), new CharMatrixProvider());
        var circuit = Circuit.of(board);

        circuit.setEdge(new Cell(0, 0), Direction.EAST, EdgeState.CONNECTED);
        assertFalse(circuit.hasContradiction());

        circuit.setEdge(new Cell(0, 0), Direction.EAST, EdgeState.BLOCKED);
        assertTrue(circuit.hasContradiction());
    }

    @Test
    void closesSubLoopDetectsPrematureLoop() {
        var board = new Matrix<>(List.of("F7.", "L..", "..."), new CharMatrixProvider());
        var circuit = Circuit.of(board);

        assertTrue(circuit.closesSubLoop(new Cell(1, 1), Direction.NORTH));
        assertFalse(circuit.closesSubLoop(new Cell(1, 1), Direction.SOUTH));
    }

    @Test
    void allTracesReachable() {
        var connected = new Matrix<>(List.of("F7", "LJ"), new CharMatrixProvider());
        var disconnected = new Matrix<>(List.of("F7#F7", "LJ#LJ"), new CharMatrixProvider());

        assertTrue(Circuit.of(connected).allTracesReachable());
        assertFalse(Circuit.of(disconnected).allTracesReachable());
    }

    @Test
    void copyIsolatesMutations() {
        var board = new Matrix<>(List.of("..", ".."), new CharMatrixProvider());
        var original = Circuit.of(board);

        var copy = original.copy();
        copy.setEdge(new Cell(0, 0), Direction.EAST, EdgeState.CONNECTED);

        assertEquals(List.of(Direction.EAST), copy.getSides(new Cell(0, 0), EdgeState.CONNECTED));
        assertTrue(original.getSides(new Cell(0, 0), EdgeState.CONNECTED).isEmpty());
    }

    @Test
    void toMatrixRendersSolvedCircuit() {
        var board = new Matrix<>(List.of("F-7", "|#|", "L-J"), new CharMatrixProvider());
        var circuit = Circuit.of(board);

        assertEquals(board, circuit.toMatrix(board));
    }
}
