package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.Direction;
import com.gotreaux.aoc.utils.matrix.Matrix;
import java.util.EnumSet;
import java.util.function.Function;

class DeduceTracesFunction implements Function<Matrix<Character>, Matrix<Character>> {

    @Override
    public Matrix<Character> apply(Matrix<Character> matrix) {
        var result = matrix.copy();

        matrix.forEach(cv -> {
            if (Trace.DAMAGED.getLabel().equals(cv.value())) {
                var deduced = deduceTrace(matrix, cv.cell());
                result.set(cv.cell(), deduced.getLabel());
            }
        });

        return result;
    }

    private static Trace deduceTrace(Matrix<Character> matrix, Cell cell) {
        var required = EnumSet.noneOf(Direction.class);
        var forbidden = EnumSet.noneOf(Direction.class);

        for (var direction : Direction.cardinal()) {
            var neighbor = neighbor(matrix, cell.move(direction));
            if (neighbor.connects(direction.opposite())) {
                required.add(direction);
            } else if (neighbor != Trace.DAMAGED) {
                forbidden.add(direction);
            }
        }

        return Trace.deduce(required, forbidden);
    }

    private static Trace neighbor(Matrix<Character> matrix, Cell cell) {
        return matrix.isWithinBounds(cell)
                ? EnumUtils.of(Trace.class, matrix.get(cell))
                : Trace.OBSTRUCTION;
    }
}
