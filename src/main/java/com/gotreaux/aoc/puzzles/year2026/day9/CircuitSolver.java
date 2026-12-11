package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

final class CircuitSolver {

    private static final int TRACE_DEGREE = 2;

    private CircuitSolver() {}

    static Matrix<Character> solve(Matrix<Character> board) {
        return search(Circuit.of(board))
                .map(solved -> solved.toMatrix(board))
                .orElseThrow(() -> new IllegalStateException("No valid circuit found"));
    }

    private static Optional<Circuit> search(Circuit circuit) {
        if (!propagate(circuit) || !circuit.allTracesReachable()) {
            return Optional.empty();
        }

        var cell = mostConstrainedCell(circuit);

        return cell.map(value -> branch(circuit, value)).orElseGet(() -> Optional.of(circuit));
    }

    private static Optional<Circuit> branch(Circuit circuit, Cell cell) {
        var side = circuit.getSides(cell, EdgeState.UNKNOWN).getFirst();

        return Stream.of(EdgeState.CONNECTED, EdgeState.BLOCKED)
                .map(state -> assuming(circuit, cell, side, state))
                .flatMap(guess -> search(guess).stream())
                .findFirst();
    }

    private static Circuit assuming(Circuit circuit, Cell cell, Direction side, EdgeState state) {
        var guess = circuit.copy();
        guess.setEdge(cell, side, state);
        return guess;
    }

    private static boolean propagate(Circuit circuit) {
        var changed = true;

        while (changed) {
            if (circuit.hasContradiction()) {
                return false;
            }
            changed = blockSubLoops(circuit);
            for (var cell : circuit.getTraces()) {
                var unknown = circuit.getSides(cell, EdgeState.UNKNOWN);
                var missing = TRACE_DEGREE - circuit.getSides(cell, EdgeState.CONNECTED).size();
                if (missing < 0 || missing > unknown.size()) {
                    return false;
                }
                if (!unknown.isEmpty() && (missing == 0 || missing == unknown.size())) {
                    var state = missing == 0 ? EdgeState.BLOCKED : EdgeState.CONNECTED;
                    unknown.forEach(side -> circuit.setEdge(cell, side, state));
                    changed = true;
                }
            }
        }

        return true;
    }

    private static boolean blockSubLoops(Circuit circuit) {
        var changed = false;

        for (var cell : circuit.getTraces()) {
            for (var side : circuit.getSides(cell, EdgeState.UNKNOWN)) {
                if (circuit.closesSubLoop(cell, side)) {
                    circuit.setEdge(cell, side, EdgeState.BLOCKED);
                    changed = true;
                }
            }
        }

        return changed;
    }

    private static Optional<Cell> mostConstrainedCell(Circuit circuit) {
        return circuit.getTraces().stream()
                .filter(cell -> !circuit.getSides(cell, EdgeState.UNKNOWN).isEmpty())
                .min(
                        Comparator.comparingInt(
                                cell -> circuit.getSides(cell, EdgeState.UNKNOWN).size()));
    }
}
