package com.gotreaux.aoc.puzzles.year2022.day1;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Comparator;
import org.springframework.stereotype.Component;

@Component
public class CalorieCountingPuzzle extends Puzzle {

    public CalorieCountingPuzzle() {
        super(2022, 1);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var elfCalories =
                inputReader.getInputGroups().stream()
                        .map(group -> group.stream().mapToInt(Integer::parseInt).sum())
                        .toList();

        int mostCalories = elfCalories.stream().max(Integer::compare).orElseThrow();

        int highestThreeCalories =
                elfCalories.stream()
                        .sorted(Comparator.reverseOrder())
                        .limit(3L)
                        .reduce(0, Integer::sum);

        return new PuzzleOutput<>(mostCalories, highestThreeCalories);
    }
}
