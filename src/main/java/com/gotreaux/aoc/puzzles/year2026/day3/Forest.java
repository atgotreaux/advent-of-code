package com.gotreaux.aoc.puzzles.year2026.day3;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.matrix.Cell;
import com.gotreaux.aoc.utils.matrix.CellValue;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.CharMatrixProvider;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

record Forest(Set<Cell> trees) {

    static Forest of(List<String> input) {
        var matrix = new Matrix<>(input, new CharMatrixProvider());

        var trees =
                matrix.stream()
                        .filter(cv -> EnumUtils.of(Position.class, cv.value()) == Position.TREE)
                        .map(CellValue::cell)
                        .collect(Collectors.toUnmodifiableSet());

        return new Forest(trees);
    }

    List<Square> findSquares() {
        return trees.stream()
                .flatMap(topLeft ->
                        trees.stream()
                                .filter(topRight ->
                                        topRight.row() >= topLeft.row()
                                                && topRight.col() > topLeft.col())
                                .map(topRight -> Square.of(topLeft, topRight)))
                .filter(square ->
                        trees.contains(square.bottomRight()) && trees.contains(square.bottomLeft()))
                .toList();
    }
}
