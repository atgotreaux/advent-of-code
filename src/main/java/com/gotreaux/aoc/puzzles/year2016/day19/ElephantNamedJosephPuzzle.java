package com.gotreaux.aoc.puzzles.year2016.day19;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class ElephantNamedJosephPuzzle extends Puzzle {

    public ElephantNamedJosephPuzzle() {
        super(2016, 19);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var elves = Long.parseLong(inputReader.getInputString());

        var party = new WhiteElephantParty(elves);

        return new PuzzleOutput<>(party.winnerStealingLeft(), party.winnerStealingAcross());
    }
}
