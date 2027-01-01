package com.gotreaux.aoc.puzzles.year2017.day10;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import org.springframework.stereotype.Component;

@Component
public class KnotHashPuzzle extends Puzzle {

    private static final int LIST_SIZE = 256;
    private static final int HASH_ROUNDS = 64;
    private static final int BLOCK_SIZE = 16;

    public KnotHashPuzzle() {
        super(2017, 10);
    }

    @Override
    public PuzzleOutput<Integer, String> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var intKnotHash = KnotHash.ofInts(input, LIST_SIZE);
        var asciiKnotHash = KnotHash.ofAscii(input, LIST_SIZE);

        var productOfFirstTwoMarks =
                intKnotHash.tie(1).stream()
                        .limit(2)
                        .mapToInt(Integer::valueOf)
                        .reduce(Math::multiplyExact)
                        .orElseThrow();

        var denseHexHash =
                asciiKnotHash.tie(HASH_ROUNDS).stream()
                        .gather(Gatherers.windowFixed(BLOCK_SIZE))
                        .map(block -> block.stream().reduce(0, (x, y) -> x ^ y))
                        .map("%02x"::formatted)
                        .collect(Collectors.joining());

        return new PuzzleOutput<>(productOfFirstTwoMarks, denseHexHash);
    }
}
