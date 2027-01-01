package com.gotreaux.aoc.utils.cartesian;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HexDirectionTest {

    @ParameterizedTest
    @MethodSource("provideLabel")
    void label(String label, HexDirection expected) {
        assertEquals(expected, EnumUtils.of(HexDirection.class, label));
    }

    private static Stream<Arguments> provideLabel() {
        return Stream.of(
                Arguments.of("n", HexDirection.NORTH),
                Arguments.of("s", HexDirection.SOUTH),
                Arguments.of("ne", HexDirection.NORTHEAST),
                Arguments.of("nw", HexDirection.NORTHWEST),
                Arguments.of("se", HexDirection.SOUTHEAST),
                Arguments.of("sw", HexDirection.SOUTHWEST));
    }
}
