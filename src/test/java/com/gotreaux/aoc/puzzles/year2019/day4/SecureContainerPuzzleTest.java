package com.gotreaux.aoc.puzzles.year2019.day4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.StringInputReader;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SecureContainerPuzzleTest {
    @ParameterizedTest
    @MethodSource("provideValidPasswords")
    void validPasswords(String input, long expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new SecureContainerPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partOne());
    }

    @ParameterizedTest
    @MethodSource("provideValidPasswordsNoLargerGroups")
    void validPasswordsNoLargerGroups(String input, long expected) {
        InputReader inputReader = new StringInputReader(input);

        var puzzle = new SecureContainerPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(expected, output.partTwo());
    }

    private static Stream<Arguments> provideValidPasswords() {
        return Stream.of(
                Arguments.of("111111-111111", 1L),
                Arguments.of("223450-223450", 0L),
                Arguments.of("123789-123789", 0L));
    }

    private static Stream<Arguments> provideValidPasswordsNoLargerGroups() {
        return Stream.of(
                Arguments.of("112233-112233", 1L),
                Arguments.of("123444-123444", 0L),
                Arguments.of("111122-111122", 1L));
    }
}
