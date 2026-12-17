package com.gotreaux.aoc.puzzles.year2015.day22;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BossTest {

    @Test
    void throwsIfUnknownAttribute() {
        assertThrows(IllegalArgumentException.class, () -> Boss.of(List.of("Unknown: 10")));
    }

    @Test
    void throwsIfHitPointsIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> Boss.of(List.of("Hit Points: -10")));
    }

    @Test
    void throwsIfDamageIsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Boss.of(List.of("Hit Points: 10", "Damage: -10")));
    }

    @Test
    void of() {
        InputReader inputReader = new ResourceInputReader<>(WizardSimulator20xxPuzzle.class);

        var boss = Boss.of(inputReader.getInputList());

        assertEquals(new Boss(13, 8), boss);
    }

    @ParameterizedTest
    @MethodSource("provideTakeDamage")
    void takeDamage(Boss boss, int amount, int expectedHitPoints) {
        var damagedBoss = boss.takeDamage(amount);

        assertEquals(expectedHitPoints, damagedBoss.hitPoints());
    }

    private static Stream<Arguments> provideTakeDamage() {
        return Stream.of(
                Arguments.of(new Boss(13, 8), 3, 10),
                Arguments.of(new Boss(10, 8), 7, 3),
                Arguments.of(new Boss(3, 8), 3, 0));
    }
}
