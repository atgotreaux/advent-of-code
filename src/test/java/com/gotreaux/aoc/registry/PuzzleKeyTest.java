package com.gotreaux.aoc.registry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PuzzleKeyTest {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Test
    void of() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var key = PuzzleKey.of(puzzle);

        assertEquals(puzzle.getYear(), key.year());
        assertEquals(puzzle.getDay(), key.day());
    }
}
