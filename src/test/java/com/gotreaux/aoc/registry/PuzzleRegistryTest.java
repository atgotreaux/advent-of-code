package com.gotreaux.aoc.registry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.exceptions.NoSuchPuzzleException;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2015.day1.ApartmentFloorPuzzle;
import java.util.Comparator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class PuzzleRegistryTest {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Autowired private ApplicationContext applicationContext;

    @Test
    void returnsMatchingPuzzle() {
        var expected = new ApartmentFloorPuzzle();

        var puzzle = puzzleRegistry.getPuzzle(expected.getYear(), expected.getDay());

        assertEquals(expected.getYear(), puzzle.getYear());
        assertEquals(expected.getDay(), puzzle.getDay());
    }

    @Test
    void throwsForInvalidYear() {
        assertThrows(NoSuchPuzzleException.class, () -> puzzleRegistry.getPuzzle(1900, 1));
    }

    @Test
    void throwsForInvalidDay() {
        assertThrows(NoSuchPuzzleException.class, () -> puzzleRegistry.getPuzzle(2015, 26));
    }

    @Test
    void returnsAllPuzzles() {
        var expected = applicationContext.getBeansOfType(Puzzle.class).size();

        assertEquals(expected, puzzleRegistry.getPuzzles().size());
    }

    @Test
    void returnsPuzzlesSortedByYearAndDay() {
        var puzzles = puzzleRegistry.getPuzzles();

        var expected =
                puzzles.stream()
                        .sorted(
                                Comparator.comparingInt(Puzzle::getYear)
                                        .thenComparingInt(Puzzle::getDay))
                        .toList();

        assertEquals(expected, puzzles);
    }

    @Test
    void randomReturnsNonNull() {
        assertNotNull(puzzleRegistry.getRandomPuzzle());
    }
}
