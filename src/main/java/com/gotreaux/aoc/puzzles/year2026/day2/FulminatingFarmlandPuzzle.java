package com.gotreaux.aoc.puzzles.year2026.day2;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class FulminatingFarmlandPuzzle extends Puzzle {

    public FulminatingFarmlandPuzzle() {
        super(2026, 2);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var program = Program.of(inputReader.getInputString());

        var rearranged = program.rearrange();

        return new PuzzleOutput<>(program.travelDistance(), rearranged.travelDistance());
    }
}
