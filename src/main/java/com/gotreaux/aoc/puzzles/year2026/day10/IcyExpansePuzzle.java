package com.gotreaux.aoc.puzzles.year2026.day10;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class IcyExpansePuzzle extends Puzzle {

    public IcyExpansePuzzle() {
        super(2026, 10);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var regions = inputReader.getInputGroups().stream().map(Region::of).toList();

        var productOfFewestIndividualInstructions =
                regions.stream()
                        .mapToLong(Region::fewestIndividualInstructions)
                        .reduce(Math::multiplyExact)
                        .orElseThrow();

        var productOfFewestBroadcastInstructions =
                regions.stream()
                        .mapToLong(Region::fewestBroadcastInstructions)
                        .reduce(Math::multiplyExact)
                        .orElseThrow();

        return new PuzzleOutput<>(
                productOfFewestIndividualInstructions, productOfFewestBroadcastInstructions);
    }
}
