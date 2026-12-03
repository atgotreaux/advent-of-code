package com.gotreaux.aoc.input.reader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.input.writer.DatabaseInputWriter;
import com.gotreaux.aoc.input.writer.InputWriter;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import com.gotreaux.aoc.service.PuzzleService;
import java.util.NoSuchElementException;
import net.bytebuddy.utility.RandomString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
class DatabaseInputReaderTest {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Autowired private PuzzleService puzzleService;

    @Test
    void throwsIfNotFound() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertThrows(NoSuchElementException.class, inputReader::getInputString);
    }

    @Test
    @DirtiesContext
    void inputAsString() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var input = RandomString.make(10);

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(input);

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertEquals(input, inputReader.getInputString());
    }

    @Test
    @DirtiesContext
    void inputAsStream() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var input = RandomString.make(10);

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(input);

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertEquals(1L, inputReader.getInputStream().count());
        assertEquals(input, inputReader.getInputStream().toList().getFirst());
    }

    @Test
    @DirtiesContext
    void puzzleInputAsList() {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var input = RandomString.make(10);

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(input);

        InputReader inputReader = new DatabaseInputReader(puzzleService, puzzle);

        assertEquals(1, inputReader.getInputList().size());
        assertEquals(input, inputReader.getInputList().getFirst());
    }
}
