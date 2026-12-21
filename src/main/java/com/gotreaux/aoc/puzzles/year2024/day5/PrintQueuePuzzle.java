package com.gotreaux.aoc.puzzles.year2024.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class PrintQueuePuzzle extends Puzzle {

    protected PrintQueuePuzzle() {
        super(2024, 5);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        var rules = groups.getFirst().stream().map(PageOrderingRule::of).toList();
        var pageUpdates = groups.get(1).stream().map(PageUpdate::of).toList();

        var sumOfCorrectOrders =
                pageUpdates.stream()
                        .filter(update -> update.isCorrectOrder(rules))
                        .mapToInt(update -> update.getMiddlePage(rules))
                        .sum();

        var sumOfIncorrectOrders =
                pageUpdates.stream()
                        .filter(update -> !update.isCorrectOrder(rules))
                        .mapToInt(update -> update.getMiddlePage(rules))
                        .sum();

        return new PuzzleOutput<>(sumOfCorrectOrders, sumOfIncorrectOrders);
    }
}
