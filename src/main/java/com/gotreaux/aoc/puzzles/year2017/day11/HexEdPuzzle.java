package com.gotreaux.aoc.puzzles.year2017.day11;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.cartesian.HexDirection;
import com.gotreaux.aoc.utils.cartesian.HexPoint;
import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.Arrays;
import org.springframework.stereotype.Component;

@Component
public class HexEdPuzzle extends Puzzle {

    public HexEdPuzzle() {
        super(2017, 11);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var steps =
                Arrays.stream(inputReader.getInputString().split(","))
                        .map(label -> EnumUtils.of(HexDirection.class, label))
                        .toList();

        var position = HexPoint.ORIGIN;
        var distance = 0;
        var furthestDistance = 0;
        for (var step : steps) {
            position = position.move(step);
            distance = position.distance(HexPoint.ORIGIN);
            furthestDistance = Math.max(furthestDistance, distance);
        }

        return new PuzzleOutput<>(distance, furthestDistance);
    }
}
