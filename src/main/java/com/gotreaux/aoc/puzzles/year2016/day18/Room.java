package com.gotreaux.aoc.puzzles.year2016.day18;

import java.util.stream.Stream;

record Room(Row firstRow) {

    long safeTiles(int rows) {
        return Stream.iterate(firstRow, Row::next).limit(rows).mapToLong(Row::safeTiles).sum();
    }
}
