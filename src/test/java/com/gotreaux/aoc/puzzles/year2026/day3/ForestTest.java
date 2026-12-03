package com.gotreaux.aoc.puzzles.year2026.day3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.matrix.Cell;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ForestTest {

    @Test
    void of() {
        var forest = Forest.of(List.of("#.", ".#"));

        assertEquals(Set.of(new Cell(0, 0), new Cell(1, 1)), forest.trees());
    }

    @Test
    void findSquares() {
        var forest = Forest.of(List.of("..#..", ".....", "#...#", ".....", "..#.."));

        assertEquals(
                List.of(new Square(new Cell(0, 2), new Cell(2, 4), new Cell(4, 2), new Cell(2, 0))),
                forest.findSquares());
    }
}
