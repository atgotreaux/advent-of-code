package com.gotreaux.aoc.puzzles.year2016.day16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class DiskTest {

    @ParameterizedTest
    @MethodSource("provideChecksum")
    void checksum(CharSequence data, String expectedChecksum) {
        var disk = new Disk(data.length());

        assertEquals(expectedChecksum, disk.checksum(i -> data.charAt(i) == '1'));
    }

    @Test
    void checksumOfDragonCurve() {
        var disk = new Disk(20);
        var dragonCurve = new DragonCurve("10000");

        assertEquals("01100", disk.checksum(dragonCurve::bitAt));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -2, 5})
    void throwsIfInvalidLength(int length) {
        assertThrows(IllegalArgumentException.class, () -> new Disk(length));
    }

    private static Stream<Arguments> provideChecksum() {
        return Stream.of(
                Arguments.of("110010110100", "100"),
                Arguments.of("10000011110010000111", "01100"),
                Arguments.of("11", "1"),
                Arguments.of("10", "0"));
    }
}
