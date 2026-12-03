package com.gotreaux.aoc.input.writer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.DatabaseInputReader;
import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.persistence.entity.PuzzleEntity;
import com.gotreaux.aoc.persistence.entity.PuzzleEntityId;
import com.gotreaux.aoc.persistence.repository.PuzzleRepository;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import com.gotreaux.aoc.service.PuzzleService;
import net.bytebuddy.utility.RandomString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest
class DatabaseInputWriterTest {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Autowired private PuzzleService puzzleService;

    @Autowired private PuzzleRepository puzzleRepository;

    @Test
    void writesNewRowToTable() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);

        var input = RandomString.make(10);

        inputWriter.write(input);

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertEquals(input, inputReader.getInputString());
    }

    @Test
    void updatesExistingRow() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(RandomString.make(10));

        var updatedInput = RandomString.make(10);

        inputWriter.write(updatedInput);

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertEquals(updatedInput, inputReader.getInputString());
        assertEquals(1L, puzzleRepository.count());
    }

    @Test
    void preservesAnswers() {
        var puzzle = puzzleRegistry.getRandomPuzzle();
        var puzzleEntityId = new PuzzleEntityId(puzzle.getYear(), puzzle.getDay());

        var partOneAnswer = RandomString.make(10);
        var partTwoAnswer = RandomString.make(10);

        var puzzleEntity =
                new PuzzleEntity(puzzle.getYear(), puzzle.getDay(), RandomString.make(10));
        puzzleEntity.setPartOneAnswer(partOneAnswer);
        puzzleEntity.setPartTwoAnswer(partTwoAnswer);
        puzzleRepository.save(puzzleEntity);

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(RandomString.make(10));

        var savedPuzzleEntity = puzzleRepository.findById(puzzleEntityId).orElseThrow();

        assertEquals(partOneAnswer, savedPuzzleEntity.getPartOneAnswer());
        assertEquals(partTwoAnswer, savedPuzzleEntity.getPartTwoAnswer());
    }
}
