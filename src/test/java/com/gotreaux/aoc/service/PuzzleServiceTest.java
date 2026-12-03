package com.gotreaux.aoc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.persistence.entity.PuzzleEntity;
import com.gotreaux.aoc.persistence.entity.PuzzleEntityId;
import com.gotreaux.aoc.persistence.repository.PuzzleRepository;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import java.util.NoSuchElementException;
import net.bytebuddy.utility.RandomString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest
class PuzzleServiceTest {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Autowired private PuzzleService puzzleService;

    @Autowired private PuzzleRepository puzzleRepository;

    @Test
    void throwsIfInputNotFound() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        assertThrows(NoSuchElementException.class, () -> puzzleService.getInput(puzzle));
    }

    @Test
    void returnsSavedInput() {
        var puzzle = puzzleRegistry.getRandomPuzzle();
        var input = RandomString.make(10);

        puzzleService.saveInput(puzzle, input);

        assertEquals(input, puzzleService.getInput(puzzle));
    }

    @Test
    void updatesExistingInputAndPreservesAnswers() {
        var puzzle = puzzleRegistry.getRandomPuzzle();
        var puzzleEntityId = new PuzzleEntityId(puzzle.getYear(), puzzle.getDay());

        var partOneAnswer = RandomString.make(10);
        var partTwoAnswer = RandomString.make(10);

        var puzzleEntity =
                new PuzzleEntity(puzzle.getYear(), puzzle.getDay(), RandomString.make(10));
        puzzleEntity.setPartOneAnswer(partOneAnswer);
        puzzleEntity.setPartTwoAnswer(partTwoAnswer);
        puzzleRepository.save(puzzleEntity);

        var updatedInput = RandomString.make(10);
        puzzleService.saveInput(puzzle, updatedInput);

        var savedPuzzleEntity = puzzleRepository.findById(puzzleEntityId).orElseThrow();

        assertEquals(updatedInput, savedPuzzleEntity.getInput());
        assertEquals(partOneAnswer, savedPuzzleEntity.getPartOneAnswer());
        assertEquals(partTwoAnswer, savedPuzzleEntity.getPartTwoAnswer());
        assertEquals(1L, puzzleRepository.count());
    }

    @Test
    void savesAnswers() {
        var puzzle = puzzleRegistry.getRandomPuzzle();
        var puzzleEntityId = new PuzzleEntityId(puzzle.getYear(), puzzle.getDay());

        var puzzleEntity =
                new PuzzleEntity(puzzle.getYear(), puzzle.getDay(), RandomString.make(10));
        puzzleEntity.setPartOneAnswer(RandomString.make(10));
        puzzleEntity.setPartTwoAnswer(RandomString.make(10));
        puzzleRepository.save(puzzleEntity);

        puzzleService.saveAnswers(puzzle, new PuzzleOutput<>(40, 40L));

        var savedPuzzleEntity = puzzleRepository.findById(puzzleEntityId).orElseThrow();

        assertEquals("40", savedPuzzleEntity.getPartOneAnswer());
        assertEquals("40", savedPuzzleEntity.getPartTwoAnswer());
    }

    @Test
    void throwsIfNoInputWhenSavingAnswers() {
        var puzzle = puzzleRegistry.getRandomPuzzle();
        var output = new PuzzleOutput<>(40, 40L);

        assertThrows(NoSuchElementException.class, () -> puzzleService.saveAnswers(puzzle, output));
    }
}
