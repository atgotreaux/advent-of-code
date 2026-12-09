package com.gotreaux.aoc.puzzles.year2026.day7;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.cartesian.Point;
import org.springframework.stereotype.Component;

@Component
public class LavaFlowsPuzzle extends Puzzle {

    private static final String SHOVEL = "SHOVEL";
    private static final String GIANT_X = "X";

    public LavaFlowsPuzzle() {
        super(2026, 7);
    }

    @Override
    public PuzzleOutput<String, String> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(Instruction::of).toList();

        var locationMap = LocationMap.of(instructions);

        var shovelCoordinates = formatPoint(locationMap.locate(SHOVEL));
        var xCoordinates = locationMap.find(GIANT_X).map(LavaFlowsPuzzle::formatPoint).orElse("");

        return new PuzzleOutput<>(shovelCoordinates, xCoordinates);
    }

    private static String formatPoint(Point point) {
        return "%d,%d".formatted(point.x(), point.y());
    }
}
