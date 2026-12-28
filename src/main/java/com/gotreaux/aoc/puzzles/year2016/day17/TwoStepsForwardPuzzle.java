package com.gotreaux.aoc.puzzles.year2016.day17;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Comparator;
import org.springframework.stereotype.Component;

@Component
public class TwoStepsForwardPuzzle extends Puzzle {

    public TwoStepsForwardPuzzle() {
        super(2016, 17);
    }

    @Override
    public PuzzleOutput<String, Integer> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var vault = new Vault(input);

        var pathsToVault = vault.pathsToVault();

        var shortestPath =
                pathsToVault.stream().min(Comparator.comparingInt(String::length)).orElseThrow();

        var longestPathLength = pathsToVault.stream().mapToInt(String::length).max().orElseThrow();

        return new PuzzleOutput<>(shortestPath, longestPathLength);
    }
}
