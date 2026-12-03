package com.gotreaux.aoc.input.writer;

import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.service.PuzzleService;

public class DatabaseInputWriter implements InputWriter {
    private final PuzzleService puzzleService;
    private final Puzzle puzzle;

    public DatabaseInputWriter(PuzzleService puzzleService, Puzzle puzzle) {
        this.puzzleService = puzzleService;
        this.puzzle = puzzle;
    }

    @Override
    public void write(String input) {
        puzzleService.saveInput(puzzle, input);
    }
}
