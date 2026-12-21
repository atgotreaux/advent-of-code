package com.gotreaux.aoc.puzzles.year2021.day4;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.matrix.Matrix;
import com.gotreaux.aoc.utils.matrix.provider.IntMatrixProvider;
import java.util.Arrays;
import org.springframework.stereotype.Component;

@Component
public class GiantSquidPuzzle extends Puzzle {

    public GiantSquidPuzzle() {
        super(2021, 4);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        var numbersDrawn =
                Arrays.stream(groups.getFirst().getFirst().split(","))
                        .mapToInt(Integer::parseInt)
                        .toArray();

        var provider = new IntMatrixProvider();
        var boards =
                groups.stream()
                        .skip(1)
                        .map(group -> new Board(new Matrix<>(group, provider)))
                        .toList();

        var firstWinningScore = 0;
        var lastWinningScore = 0;
        for (var numberDrawn : numbersDrawn) {
            for (var board : boards.stream().filter(board -> !board.isWinner()).toList()) {
                board.mark(numberDrawn);
                if (board.isWinner()) {
                    var score = numberDrawn * board.getScore();
                    if (firstWinningScore == 0) {
                        firstWinningScore = score;
                    }
                    lastWinningScore = score;
                }
            }
        }

        return new PuzzleOutput<>(firstWinningScore, lastWinningScore);
    }
}
