package com.gotreaux.aoc.puzzles.year2016.day13;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.cartesian.Point;
import org.springframework.stereotype.Component;

@Component
public class TwistyLittleCubiclesMazePuzzle extends Puzzle {

    private static final Point START = new Point(1, 1);
    private static final Point TARGET = new Point(31, 39);
    private static final int MAX_STEPS = 50;

    public TwistyLittleCubiclesMazePuzzle() {
        super(2016, 13);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var favoriteNumber = Integer.parseInt(inputReader.getInputString().strip());

        var maze = new CubicleMaze(favoriteNumber);

        var fewestSteps = maze.fewestSteps(START, TARGET);
        var reachableLocations = maze.reachableLocations(START, MAX_STEPS);

        return new PuzzleOutput<>(fewestSteps, reachableLocations);
    }
}
