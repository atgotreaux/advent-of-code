package com.gotreaux.aoc.puzzles.year2026.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.matrix.Direction;
import java.util.List;
import org.junit.jupiter.api.Test;

class FloorplanTest {

    @Test
    void fewestStepsNotFound() {
        var floorplan = Floorplan.of(List.of("##.##", "###.#", "..#..", "#.###", "##.##"));

        assertEquals(-1, floorplan.deploy().fewestSteps(Direction.WEST, Direction.EAST));
    }
}
