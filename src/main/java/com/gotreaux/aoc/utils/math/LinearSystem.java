package com.gotreaux.aoc.utils.math;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.SequencedSet;

public class LinearSystem<V> {

    private final List<LinearEquation<V>> equations = new ArrayList<>();

    public LinearSystem() {}

    public LinearSystem(Collection<LinearEquation<V>> equations) {
        this.equations.addAll(equations);
    }

    public void addEquation(Map<V, Rational> coefficients, Rational constant) {
        addEquation(new LinearEquation<>(coefficients, constant));
    }

    public void addEquation(LinearEquation<V> equation) {
        equations.add(equation);
    }

    public Map<V, Rational> solve() {
        List<LinearEquation<V>> rows = new ArrayList<>(equations);
        SequencedSet<V> variables = new LinkedHashSet<>();
        rows.forEach(row -> variables.addAll(row.coefficients().keySet()));

        var pivotRow = 0;
        for (var variable : variables) {
            if (pivotRow >= rows.size()) {
                break;
            }
            var selected = findPivotRow(rows, pivotRow, variable);
            if (selected == -1) {
                continue;
            }

            Collections.swap(rows, pivotRow, selected);
            var pivot = rows.get(pivotRow).normalize(variable);
            rows.set(pivotRow, pivot);

            for (var r = 0; r < rows.size(); r++) {
                if (r != pivotRow) {
                    rows.set(r, rows.get(r).eliminate(variable, pivot));
                }
            }

            pivotRow++;
        }

        Map<V, Rational> solved = new HashMap<>();
        for (var row : rows) {
            if (row.isInconsistent()) {
                throw new IllegalStateException("Linear system is inconsistent");
            }
            if (row.coefficients().size() == 1) {
                var variable = row.coefficients().keySet().iterator().next();
                solved.put(variable, row.constant());
            }
        }

        return Map.copyOf(solved);
    }

    private static <V> int findPivotRow(List<LinearEquation<V>> rows, int startRow, V variable) {
        var bestRow = -1;
        var bestSize = Integer.MAX_VALUE;
        for (var r = startRow; r < rows.size(); r++) {
            var coefficients = rows.get(r).coefficients();
            if (coefficients.containsKey(variable) && coefficients.size() < bestSize) {
                bestRow = r;
                bestSize = coefficients.size();
            }
        }
        return bestRow;
    }
}
