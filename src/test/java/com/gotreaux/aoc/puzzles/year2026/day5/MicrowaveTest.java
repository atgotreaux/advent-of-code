package com.gotreaux.aoc.puzzles.year2026.day5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.puzzles.year2026.day5.button.AppendButton;
import com.gotreaux.aoc.puzzles.year2026.day5.button.BackspaceButton;
import com.gotreaux.aoc.puzzles.year2026.day5.button.Button;
import com.gotreaux.aoc.puzzles.year2026.day5.button.DivideButton;
import com.gotreaux.aoc.puzzles.year2026.day5.button.MultiplyButton;
import com.gotreaux.aoc.puzzles.year2026.day5.button.OctalButton;
import com.gotreaux.aoc.puzzles.year2026.day5.button.ReplaceButton;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MicrowaveTest {

    @Test
    void throwsIfEmptyButtons() {
        assertThrows(IllegalArgumentException.class, () -> new Microwave(List.of()));
    }

    @Test
    void throwsIfNegativeMaxPresses() {
        var microwave = new Microwave(List.of(new AppendButton(9)));

        assertThrows(IllegalArgumentException.class, () -> microwave.reachableCookTimes(-1));
    }

    @Test
    void throwsIfNegativeMaxDisplayValue() {
        var microwave = new Microwave(List.of(new AppendButton(9)));

        assertThrows(IllegalArgumentException.class, () -> microwave.allReachableCookTimes(-1));
    }

    @ParameterizedTest
    @MethodSource("provideReachableCookTimes")
    void reachableCookTimes(List<Button> buttons, int maxPresses, Set<Integer> expected) {
        var microwave = new Microwave(buttons);

        assertEquals(expected, microwave.reachableCookTimes(maxPresses));
    }

    @ParameterizedTest
    @MethodSource("provideAllReachableCookTimes")
    void allReachableCookTimes(List<Button> buttons, int maxDisplayValue, Set<Integer> expected) {
        var microwave = new Microwave(buttons);

        assertEquals(expected, microwave.allReachableCookTimes(maxDisplayValue));
    }

    private static Stream<Arguments> provideReachableCookTimes() {
        var exampleButtons =
                List.<Button>of(
                        new AppendButton(9),
                        new MultiplyButton(9),
                        new DivideButton(2),
                        new ReplaceButton(1, 9),
                        new OctalButton(),
                        new BackspaceButton());

        return Stream.of(
                Arguments.of(exampleButtons, 0, Set.of(0)),
                Arguments.of(
                        exampleButtons,
                        3,
                        Set.of(
                                0, 1, 2, 4, 5, 8, 9, 11, 13, 36, 40, 49, 81, 89, 99, 119, 121, 143,
                                729, 819, 891, 999)),
                Arguments.of(List.of(new AppendButton(9)), 3, Set.of(0, 9, 99, 999)),
                Arguments.of(List.of(new BackspaceButton()), 3, Set.of(0)));
    }

    private static Stream<Arguments> provideAllReachableCookTimes() {
        return Stream.of(
                Arguments.of(
                        List.<Button>of(new AppendButton(4096), new MultiplyButton(2)),
                        9999,
                        Set.of(0, 4096, 8192)),
                Arguments.of(List.of(new AppendButton(9)), 9999, Set.of(0, 9, 99, 999, 9999)),
                Arguments.of(List.of(new AppendButton(9)), 0, Set.of(0)));
    }
}
