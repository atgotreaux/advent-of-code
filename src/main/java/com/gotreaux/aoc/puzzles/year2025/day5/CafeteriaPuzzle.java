package com.gotreaux.aoc.puzzles.year2025.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class CafeteriaPuzzle extends Puzzle {

    public CafeteriaPuzzle() {
        super(2025, 5);
    }

    @Override
    public PuzzleOutput<Integer, Long> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        var rangeManager = new RangeManager();
        groups.getFirst().stream().map(Range::of).forEach(rangeManager::addRange);

        var ingredients = groups.get(1).stream().map(Long::parseLong).toList();

        var ranges = rangeManager.getRanges();

        var numberOfFreshIngredients = 0;
        for (var ingredient : ingredients) {
            if (ranges.stream().anyMatch(range -> range.contains(ingredient))) {
                numberOfFreshIngredients++;
            }
        }

        var totalFreshIngredientSize = ranges.stream().mapToLong(Range::size).sum();

        return new PuzzleOutput<>(numberOfFreshIngredients, totalFreshIngredientSize);
    }
}
