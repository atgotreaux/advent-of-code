package com.gotreaux.aoc.puzzles.year2017.day10;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.crypto.KnotHash;
import org.springframework.stereotype.Component;

@Component
public class KnotHashPuzzle extends Puzzle {

    private static final int LIST_SIZE = 256;

    public KnotHashPuzzle() {
        super(2017, 10);
    }

    @Override
    public PuzzleOutput<Integer, String> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var knotHash = KnotHash.ofInts(input, LIST_SIZE);

        var productOfFirstTwoMarks =
                knotHash.tie(1).stream()
                        .limit(2)
                        .mapToInt(Integer::valueOf)
                        .reduce(Math::multiplyExact)
                        .orElseThrow();

        var denseHexHash = KnotHash.hash(input);

        return new PuzzleOutput<>(productOfFirstTwoMarks, denseHexHash);
    }
}
