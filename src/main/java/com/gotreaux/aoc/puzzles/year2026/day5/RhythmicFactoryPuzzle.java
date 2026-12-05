package com.gotreaux.aoc.puzzles.year2026.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2026.day5.button.ButtonFactory;
import java.util.Arrays;
import org.springframework.stereotype.Component;

@Component
public class RhythmicFactoryPuzzle extends Puzzle {

    private static final int MAX_PRESSES = 3;
    private static final int MAX_DISPLAY_VALUE = 9999;

    public RhythmicFactoryPuzzle() {
        super(2026, 5);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var buttons =
                Arrays.stream(inputReader.getInputString().split(" "))
                        .map(ButtonFactory::of)
                        .toList();

        var microwave = new Microwave(buttons);

        var sumOfPossibleNumbers =
                microwave.reachableCookTimes(MAX_PRESSES).stream().reduce(0, Integer::sum);

        var sumOfAllPossibleNumbers =
                microwave.allReachableCookTimes(MAX_DISPLAY_VALUE).stream().reduce(0, Integer::sum);

        return new PuzzleOutput<>(sumOfPossibleNumbers, sumOfAllPossibleNumbers);
    }
}
