package com.gotreaux.aoc.puzzles.year2026.day9;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.matrix.Direction;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TraceTest {

    @ParameterizedTest
    @MethodSource("provideDeduce")
    void deduce(Collection<Direction> required, Collection<Direction> forbidden, Trace expected) {
        assertEquals(expected, Trace.deduce(required, forbidden));
    }

    private static Stream<Arguments> provideDeduce() {
        return Stream.of(
                Arguments.of(Set.of(Direction.NORTH, Direction.SOUTH), Set.of(), Trace.VERTICAL),
                Arguments.of(Set.of(Direction.EAST, Direction.WEST), Set.of(), Trace.HORIZONTAL),
                Arguments.of(Set.of(), Set.of(Direction.NORTH, Direction.WEST), Trace.SOUTH_EAST),
                Arguments.of(Set.of(), Set.of(Direction.NORTH, Direction.EAST), Trace.SOUTH_WEST),
                Arguments.of(Set.of(), Set.of(Direction.SOUTH, Direction.WEST), Trace.NORTH_EAST),
                Arguments.of(Set.of(), Set.of(Direction.SOUTH, Direction.EAST), Trace.NORTH_WEST),
                Arguments.of(Set.of(Direction.NORTH), Set.of(Direction.EAST), Trace.DAMAGED),
                Arguments.of(Set.of(), Set.of(), Trace.DAMAGED));
    }
}
