package com.gotreaux.aoc.utils.math;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public record LinearEquation<V>(Map<V, Rational> coefficients, Rational constant) {

    public LinearEquation {
        coefficients =
                coefficients.entrySet().stream()
                        .filter(entry -> !entry.getValue().isZero())
                        .collect(
                                Collectors.toUnmodifiableMap(
                                        Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<V, Rational> coefficients() {
        return Map.copyOf(coefficients);
    }

    boolean isInconsistent() {
        return coefficients.isEmpty() && !constant.isZero();
    }

    LinearEquation<V> normalize(V pivotVariable) {
        var pivot = coefficients.get(pivotVariable);
        if (pivot == null) {
            throw new IllegalArgumentException("Missing pivot variable: " + pivotVariable);
        }
        if (pivot.equals(Rational.ONE)) {
            return this;
        }

        var normalizedCoefficients =
                coefficients.entrySet().stream()
                        .collect(
                                Collectors.toUnmodifiableMap(
                                        Map.Entry::getKey,
                                        entry -> entry.getValue().divide(pivot)));

        return new LinearEquation<>(normalizedCoefficients, constant.divide(pivot));
    }

    LinearEquation<V> eliminate(V pivotVariable, LinearEquation<V> normalizedPivot) {
        var factor = coefficients.get(pivotVariable);
        if (factor == null) {
            return this;
        }

        Map<V, Rational> updated = new HashMap<>(coefficients);
        for (var entry : normalizedPivot.coefficients().entrySet()) {
            var variable = entry.getKey();
            var value =
                    updated.getOrDefault(variable, Rational.ZERO)
                            .subtract(factor.multiply(entry.getValue()));
            updated.put(variable, value);
        }

        return new LinearEquation<>(
                updated, constant.subtract(factor.multiply(normalizedPivot.constant())));
    }
}
