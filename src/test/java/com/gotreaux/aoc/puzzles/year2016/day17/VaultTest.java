package com.gotreaux.aoc.puzzles.year2016.day17;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class VaultTest {

    @ParameterizedTest
    @MethodSource("provideNeighbors")
    void neighbors(Room room, List<Room> expected) {
        var vault = new Vault("hijkl");

        assertEquals(expected, vault.neighbors(room));
    }

    @Test
    void throwsIfPasscodeIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Vault("   "));
    }

    private static Stream<Arguments> provideNeighbors() {
        return Stream.of(
                Arguments.of(new Room(Point.ORIGIN, ""), List.of(new Room(new Point(0, 1), "D"))),
                Arguments.of(
                        new Room(new Point(0, 1), "D"),
                        List.of(new Room(Point.ORIGIN, "DU"), new Room(new Point(1, 1), "DR"))),
                Arguments.of(new Room(new Point(1, 1), "DR"), List.of()),
                Arguments.of(
                        new Room(Point.ORIGIN, "DU"), List.of(new Room(new Point(1, 0), "DUR"))));
    }
}
