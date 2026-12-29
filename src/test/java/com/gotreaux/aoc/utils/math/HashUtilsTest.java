package com.gotreaux.aoc.utils.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Collection;
import java.util.HashSet;
import java.util.random.RandomGenerator;
import java.util.stream.Stream;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HashUtilsTest {

    @RepeatedTest(5)
    void consistentHash() {
        var generator = RandomGenerator.getDefault();
        var first = generator.nextInt();
        var second = generator.nextInt();

        assertEquals(HashUtils.hash(first, second), HashUtils.hash(first, second));
    }

    @Test
    void distinctHashesOnDenseGrid() {
        var min = -200;
        var max = 200;
        var side = max - min + 1;
        Collection<Integer> hashes = new HashSet<>(side * side);

        for (var first = min; first <= max; first++) {
            for (var second = min; second <= max; second++) {
                hashes.add(HashUtils.hash(first, second));
            }
        }

        assertEquals(side * side, hashes.size());
    }

    @ParameterizedTest
    @MethodSource("provideOrderDependentHash")
    void orderDependentHash(int first, int second) {
        assertNotEquals(HashUtils.hash(first, second), HashUtils.hash(second, first));
    }

    private static Stream<Arguments> provideOrderDependentHash() {
        return Stream.of(
                Arguments.of(0, 1),
                Arguments.of(1, 2),
                Arguments.of(-5, 5),
                Arguments.of(1, -31),
                Arguments.of(Integer.MIN_VALUE, Integer.MAX_VALUE));
    }
}
