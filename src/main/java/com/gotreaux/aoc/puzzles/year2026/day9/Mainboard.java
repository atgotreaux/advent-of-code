package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.matrix.CellValue;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.function.Function;

record Mainboard(Matrix<Character> matrix) {

    private static final long COLUMN_FACTOR = 1000L;

    static Mainboard of(List<String> input) {
        return new Mainboard(new Matrix<>(input, new CharMatrixProvider()));
    }

    Mainboard deduceTraces() {
        Function<Matrix<Character>, Matrix<Character>> deduce = new DeduceTracesFunction();

        var current = matrix;
        var next = deduce.apply(current);
        while (!current.equals(next)) {
            current = next;
            next = deduce.apply(next);
        }

        return new Mainboard(current);
    }

    Mainboard closeCircuit() {
        return new Mainboard(CircuitSolver.solve(matrix));
    }

    long getPrintTime() {
        return matrix.stream().mapToLong(Mainboard::getTilePrintTime).reduce(0L, Math::addExact);
    }

    private static long getTilePrintTime(CellValue<Character> cv) {
        var trace = EnumUtils.of(Trace.class, cv.value());
        var cell = cv.cell();
        var positionFactor =
                Math.addExact(1L + cell.row(), Math.multiplyExact(COLUMN_FACTOR, cell.col()));
        return Math.multiplyExact(positionFactor, trace.getBasePrintTime());
    }
}
