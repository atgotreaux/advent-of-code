package com.gotreaux.aoc.puzzles.year2016.day12;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import org.junit.jupiter.api.Test;

class LeonardosMonorailPuzzleTest {

    @Test
    void valueOfRegisterA() {
        InputReader inputReader = new ResourceInputReader<>(LeonardosMonorailPuzzle.class);

        var puzzle = new LeonardosMonorailPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(42L, output.partOne());
    }

    @Test
    void valueOfRegisterAWithIgnitionKey() {
        InputReader inputReader =
                new ResourceInputReader<>(LeonardosMonorailPuzzle.class, "ExampleTwo.txt");

        var puzzle = new LeonardosMonorailPuzzle();

        var output = puzzle.solve(inputReader);

        assertEquals(1L, output.partTwo());
    }
}
