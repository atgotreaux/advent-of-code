package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MathUtilsTest {

    @ParameterizedTest
    @MethodSource("provideLcm")
    void lcm(long x, long y, long expectedLcm) {
        assertEquals(expectedLcm, MathUtils.lcm(x, y));
    }

    @ParameterizedTest
    @MethodSource("provideGcd")
    void gcd(long x, long y, long expectedGcd) {
        assertEquals(expectedGcd, MathUtils.gcd(x, y));
    }

    @ParameterizedTest
    @MethodSource("provideConsecutiveSum")
    void consecutiveSum(long x, long expectedSum) {
        assertEquals(expectedSum, MathUtils.consecutiveSum(x));
    }

    @ParameterizedTest
    @MethodSource("provideFloorPower")
    void floorPower(long value, long base, long expectedPower) {
        assertEquals(expectedPower, MathUtils.floorPower(value, base));
    }

    @ParameterizedTest
    @MethodSource("provideThrowsIfInvalidFloorPower")
    void throwsIfInvalidFloorPower(long value, long base) {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.floorPower(value, base));
    }

    private static Stream<Arguments> provideLcm() {
        return Stream.of(
                Arguments.of(4L, 6L, 12L),
                Arguments.of(6L, 8L, 24L),
                Arguments.of(12L, 16L, 48L),
                Arguments.of(12L, 9L, 36L));
    }

    private static Stream<Arguments> provideGcd() {
        return Stream.of(
                Arguments.of(18L, 27L, 9L),
                Arguments.of(30L, 42L, 6L),
                Arguments.of(60L, 90L, 30L),
                Arguments.of(198L, 360L, 18L));
    }

    private static Stream<Arguments> provideConsecutiveSum() {
        return Stream.of(
                Arguments.of(11L, 66L),
                Arguments.of(4L, 10L),
                Arguments.of(3L, 6L),
                Arguments.of(5L, 15L),
                Arguments.of(9L, 45L),
                Arguments.of(100_000L, 5_000_050_000L));
    }

    private static Stream<Arguments> provideFloorPower() {
        return Stream.of(
                Arguments.of(1L, 2L, 1L),
                Arguments.of(7L, 2L, 4L),
                Arguments.of(8L, 2L, 8L),
                Arguments.of(1L, 3L, 1L),
                Arguments.of(8L, 3L, 3L),
                Arguments.of(9L, 3L, 9L));
    }

    private static Stream<Arguments> provideThrowsIfInvalidFloorPower() {
        return Stream.of(
                Arguments.of(0L, 3L),
                Arguments.of(-1L, 3L),
                Arguments.of(9L, 1L),
                Arguments.of(9L, 0L),
                Arguments.of(9L, -3L));
    }
}
