package com.gotreaux.aoc.puzzles.year2017.day14;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class DiskDefragmentationPuzzle extends Puzzle {

    public DiskDefragmentationPuzzle() {
        super(2017, 14);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var disk = Disk.of(input);

        return new PuzzleOutput<>(disk.countUsedSquares(), disk.countRegions());
    }
}
