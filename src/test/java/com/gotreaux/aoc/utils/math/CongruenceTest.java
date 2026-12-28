package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class CongruenceTest {

    @ParameterizedTest
    @MethodSource("provideNormalizesRemainder")
    void normalizesRemainder(long rawRemainder, long modulus, long expectedRemainder) {
        var congruence = new Congruence(rawRemainder, modulus);

        assertEquals(expectedRemainder, congruence.remainder());
        assertEquals(modulus, congruence.modulus());
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, -1L, -10L})
    void throwsIfModulusIsNonPositive(long modulus) {
        assertThrows(IllegalArgumentException.class, () -> new Congruence(0L, modulus));
    }

    @ParameterizedTest
    @MethodSource("provideAny")
    void any(Congruence congruence) {
        assertEquals(congruence, Congruence.ANY.intersect(congruence));
        assertEquals(congruence, congruence.intersect(Congruence.ANY));
    }

    @ParameterizedTest
    @MethodSource("provideIntersect")
    void intersect(Collection<Congruence> congruences, Congruence expected) {
        assertEquals(expected, congruences.stream().reduce(Congruence.ANY, Congruence::intersect));
    }

    @ParameterizedTest
    @MethodSource("provideInconsistent")
    void throwsIfInconsistent(Congruence first, Congruence second) {
        assertThrows(IllegalArgumentException.class, () -> first.intersect(second));
    }

    private static Stream<Arguments> provideNormalizesRemainder() {
        return Stream.of(
                Arguments.of(3L, 5L, 3L),
                Arguments.of(-1L, 5L, 4L),
                Arguments.of(9L, 5L, 4L),
                Arguments.of(-10L, 5L, 0L));
    }

    private static Stream<Congruence> provideAny() {
        return Stream.of(Congruence.ANY, new Congruence(3L, 7L), new Congruence(5L, 10L));
    }

    private static Stream<Arguments> provideIntersect() {
        return Stream.of(
                Arguments.of(List.of(), Congruence.ANY),
                Arguments.of(List.of(new Congruence(3L, 7L)), new Congruence(3L, 7L)),
                Arguments.of(
                        List.of(new Congruence(0L, 5L), new Congruence(1L, 2L)),
                        new Congruence(5L, 10L)),
                Arguments.of(
                        List.of(new Congruence(1L, 2L), new Congruence(0L, 5L)),
                        new Congruence(5L, 10L)),
                Arguments.of(
                        List.of(
                                new Congruence(2L, 3L),
                                new Congruence(3L, 5L),
                                new Congruence(2L, 7L)),
                        new Congruence(23L, 105L)),
                Arguments.of(
                        List.of(new Congruence(1L, 4L), new Congruence(5L, 6L)),
                        new Congruence(5L, 12L)),
                Arguments.of(
                        List.of(new Congruence(5L, 6L), new Congruence(2L, 3L)),
                        new Congruence(5L, 6L)),
                Arguments.of(
                        List.of(new Congruence(2L, 3L), new Congruence(5L, 6L)),
                        new Congruence(5L, 6L)),
                Arguments.of(
                        List.of(
                                new Congruence(0L, 17L),
                                new Congruence(-2L, 13L),
                                new Congruence(-3L, 19L)),
                        new Congruence(3417L, 4199L)),
                Arguments.of(
                        List.of(
                                new Congruence(5_000_000_000_123_456_789L, 3_000_000_001L),
                                new Congruence(5_000_000_000_123_456_789L, 3_000_000_003L)),
                        new Congruence(
                                5_000_000_000_123_456_789L, 3_000_000_001L * 3_000_000_003L)));
    }

    private static Stream<Arguments> provideInconsistent() {
        return Stream.of(
                Arguments.of(new Congruence(0L, 2L), new Congruence(1L, 2L)),
                Arguments.of(new Congruence(1L, 4L), new Congruence(2L, 6L)));
    }
}
