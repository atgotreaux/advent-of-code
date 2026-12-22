package com.gotreaux.aoc.puzzles.year2016.day10;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.stream.IntStream;
import org.springframework.stereotype.Component;

@Component
public class BalanceBotsPuzzle extends Puzzle {

    public BalanceBotsPuzzle() {
        super(2016, 10);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var factory = Factory.of(inputReader.getInputList());

        var results = factory.run();

        var comparisonBotId = results.getComparisonId(61, 17);
        var productOfOutputs =
                IntStream.of(0, 1, 2).map(results::getOutput).reduce(1, Math::multiplyExact);

        return new PuzzleOutput<>(comparisonBotId, productOfOutputs);
    }
}
