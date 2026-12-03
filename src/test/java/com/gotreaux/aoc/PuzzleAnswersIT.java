package com.gotreaux.aoc;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import com.gotreaux.aoc.input.reader.InputReaderFactory;
import com.gotreaux.aoc.persistence.entity.PuzzleEntity;
import com.gotreaux.aoc.persistence.entity.PuzzleEntityId;
import com.gotreaux.aoc.persistence.repository.PuzzleRepository;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("h2")
class PuzzleAnswersIT {

    @Autowired private PuzzleRegistry puzzleRegistry;

    @Autowired private PuzzleRepository puzzleRepository;

    @Autowired private InputReaderFactory inputReaderFactory;

    @TestFactory
    Stream<DynamicTest> recordedAnswers() {
        return puzzleRegistry.getPuzzles().stream()
                .map(puzzle ->
                        dynamicTest(
                                "%d Day %d".formatted(puzzle.getYear(), puzzle.getDay()),
                                () -> assertRecordedAnswers(puzzle)));
    }

    private void assertRecordedAnswers(Puzzle puzzle) {
        var recorded =
                puzzleRepository
                        .findById(new PuzzleEntityId(puzzle.getYear(), puzzle.getDay()))
                        .filter(PuzzleAnswersIT::hasRecordedAnswers);

        assumeTrue(recorded.isPresent(), "no recorded answers");

        var puzzleEntity = recorded.orElseThrow();
        var inputReader = inputReaderFactory.create(puzzle, InputReaderFactory.DATABASE_READER);
        var output = puzzle.solve(inputReader);

        assertAll(
                () ->
                        assertEquals(
                                puzzleEntity.getPartOneAnswer(), String.valueOf(output.partOne())),
                () ->
                        assertEquals(
                                puzzleEntity.getPartTwoAnswer(), String.valueOf(output.partTwo())));
    }

    private static boolean hasRecordedAnswers(PuzzleEntity puzzleEntity) {
        return puzzleEntity.getPartOneAnswer() != null && puzzleEntity.getPartTwoAnswer() != null;
    }
}
