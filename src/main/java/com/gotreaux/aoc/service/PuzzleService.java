package com.gotreaux.aoc.service;

import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.persistence.entity.PuzzleEntity;
import com.gotreaux.aoc.persistence.entity.PuzzleEntityId;
import com.gotreaux.aoc.persistence.repository.PuzzleRepository;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PuzzleService {

    private static final Logger logger = LoggerFactory.getLogger(PuzzleService.class);

    private final PuzzleRepository puzzleRepository;

    PuzzleService(PuzzleRepository puzzleRepository) {
        this.puzzleRepository = puzzleRepository;
    }

    @Transactional(readOnly = true)
    public String getInput(Puzzle puzzle) {
        var inputKey = new PuzzleEntityId(puzzle.getYear(), puzzle.getDay());

        logger.debug(
                "Loading input for puzzle of year '{}' and day '{}'",
                puzzle.getYear(),
                puzzle.getDay());

        return puzzleRepository.findById(inputKey).map(PuzzleEntity::getInput).orElseThrow();
    }

    @Transactional
    public void saveInput(Puzzle puzzle, String input) {
        var puzzleEntity =
                puzzleRepository
                        .findById(new PuzzleEntityId(puzzle.getYear(), puzzle.getDay()))
                        .orElseGet(
                                () -> new PuzzleEntity(puzzle.getYear(), puzzle.getDay(), input));

        logger.debug(
                "Saving input for puzzle of year '{}' and day '{}'",
                puzzle.getYear(),
                puzzle.getDay());

        puzzleEntity.setInput(input);

        puzzleRepository.save(puzzleEntity);
    }

    @Transactional
    public void saveAnswers(Puzzle puzzle, PuzzleOutput<?, ?> output) {
        var puzzleEntity =
                puzzleRepository
                        .findById(new PuzzleEntityId(puzzle.getYear(), puzzle.getDay()))
                        .orElseThrow();

        var partOneAnswer = String.valueOf(output.partOne());
        var partTwoAnswer = String.valueOf(output.partTwo());

        logger.debug(
                "Saving answers for puzzle of year '{}' and day '{}': part one '{}' -> '{}', part two '{}' -> '{}'",
                puzzle.getYear(),
                puzzle.getDay(),
                puzzleEntity.getPartOneAnswer(),
                partOneAnswer,
                puzzleEntity.getPartTwoAnswer(),
                partTwoAnswer);

        puzzleEntity.setPartOneAnswer(partOneAnswer);
        puzzleEntity.setPartTwoAnswer(partTwoAnswer);

        puzzleRepository.save(puzzleEntity);
    }
}
