package com.gotreaux.aoc.input.reader;

import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.service.PuzzleService;
import java.util.List;
import java.util.stream.Stream;

public class DatabaseInputReader implements InputReader {

    private final PuzzleService puzzleService;
    private final Puzzle puzzle;

    public DatabaseInputReader(PuzzleService puzzleService, Puzzle puzzle) {
        this.puzzleService = puzzleService;
        this.puzzle = puzzle;
    }

    @Override
    public String getInputString() {
        return puzzleService.getInput(puzzle);
    }

    @Override
    public Stream<String> getInputStream() {
        var puzzleInput = puzzleService.getInput(puzzle);

        return Stream.of(puzzleInput.split("\n"));
    }

    @Override
    public List<String> getInputList() {
        var puzzleInput = puzzleService.getInput(puzzle);

        return List.of(puzzleInput.split("\n"));
    }
}
