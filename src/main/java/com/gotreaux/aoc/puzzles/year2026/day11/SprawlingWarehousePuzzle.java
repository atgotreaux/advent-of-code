package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class SprawlingWarehousePuzzle extends Puzzle {

    private static final long ITEM_NUMBER = 2026L;

    public SprawlingWarehousePuzzle() {
        super(2026, 11);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var software =
                new LogisticsSoftware(inputReader.getInputStream().map(Instruction::of).toList());

        return new PuzzleOutput<>(
                software.applyAsLong(ITEM_NUMBER), software.preimage(ITEM_NUMBER).size());
    }
}
