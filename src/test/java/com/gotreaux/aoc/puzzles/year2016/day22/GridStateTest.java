package com.gotreaux.aoc.puzzles.year2016.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class GridStateTest {

    @ParameterizedTest
    @MethodSource("provideNextStates")
    void nextStates(Set<Point> movable, List<GridState> expected) {
        var state = new GridState(new Point(1, 1), new Point(1, 0));

        assertEquals(expected, state.nextStates(movable));
    }

    private static Stream<Arguments> provideNextStates() {
        var empty = new Point(1, 1);
        var goal = new Point(1, 0);
        var left = new Point(0, 1);

        return Stream.of(
                Arguments.of(Set.of(empty), List.of()),
                Arguments.of(Set.of(empty, goal), List.of(new GridState(goal, empty))),
                Arguments.of(Set.of(empty, left), List.of(new GridState(left, goal))));
    }
}
