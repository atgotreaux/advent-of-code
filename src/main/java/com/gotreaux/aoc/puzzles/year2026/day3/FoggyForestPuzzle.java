package com.gotreaux.aoc.puzzles.year2026.day3;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class FoggyForestPuzzle extends Puzzle {

    public FoggyForestPuzzle() {
        super(2026, 3);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var forest = Forest.of(inputReader.getInputList());

        var squares = forest.findSquares();

        var gridAlignedSquares =
                Math.toIntExact(squares.stream().filter(Square::isGridAligned).count());

        return new PuzzleOutput<>(gridAlignedSquares, squares.size());
    }
}
