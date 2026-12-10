package com.gotreaux.aoc.puzzles.year2026.day8;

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
import org.junit.jupiter.params.provider.ValueSource;

class PasswordGeneratorTest {

    @Test
    void of() {
        InputReader inputReader = new ResourceInputReader<>(WordPassPuzzle.class);

        var passwordGenerator = PasswordGenerator.of(inputReader.getInputList());

        assertEquals(new PasswordGenerator("abcde", 60L, 8), passwordGenerator);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Seed", "Seed: ", "Seed: a: b"})
    void throwsIfInvalidInputLine(String line) {
        assertThrows(IllegalArgumentException.class, () -> PasswordGenerator.of(List.of(line)));
    }

    @Test
    void throwsIfUnknownAttribute() {
        assertThrows(IllegalArgumentException.class, () -> PasswordGenerator.of(List.of("X: ab")));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "a"})
    void throwsIfInvalidSeedLength(String seed) {
        assertThrows(IllegalArgumentException.class, () -> new PasswordGenerator(seed, 60L, 8));
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, -1L})
    void throwsIfInvalidPasswordStart(long passwordStart) {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PasswordGenerator("abcde", passwordStart, 8));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void throwsIfInvalidPasswordLength(int passwordLength) {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PasswordGenerator("abcde", 60L, passwordLength));
    }

    @Test
    void shiftStart() {
        var generator = new PasswordGenerator("abcde", 60L, 8);

        var shifted = generator.shiftStart(100_000_000_000_000L);

        assertEquals(new PasswordGenerator("abcde", 100_000_000_000_060L, 8), shifted);
    }

    @ParameterizedTest
    @MethodSource("provideGenerate")
    void generate(PasswordGenerator generator, String expected) {
        assertEquals(expected, generator.generate());
    }

    private static Stream<Arguments> provideGenerate() {
        return Stream.of(
                Arguments.of(new PasswordGenerator("abcde", 60L, 8), "dceacbed"),
                Arguments.of(new PasswordGenerator("abcde", 100_000_000_000_060L, 8), "edebcaac"));
    }
}
