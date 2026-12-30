package com.gotreaux.aoc.puzzles.year2025.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import org.springframework.stereotype.Component;

@Component
public class CafeteriaPuzzle extends Puzzle {

    public CafeteriaPuzzle() {
        super(2025, 5);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        var freshIngredients = RangeSet.of(groups.getFirst().stream().map(Range::of).toList());

        var numberOfFreshIngredients =
                groups.get(1).stream()
                        .mapToLong(Long::parseLong)
                        .filter(freshIngredients::contains)
                        .count();

        return new PuzzleOutput<>(numberOfFreshIngredients, freshIngredients.size());
    }
}
