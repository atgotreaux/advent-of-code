package com.gotreaux.aoc.puzzles.year2017.day13;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.stream.IntStream;
import org.springframework.stereotype.Component;

@Component
public class PacketScannersPuzzle extends Puzzle {

    private static final int NO_DELAY = 0;

    public PacketScannersPuzzle() {
        super(2017, 13);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var layers = inputReader.getInputStream().map(Layer::of).toList();

        var tripSeverity =
                layers.stream()
                        .filter(layer -> layer.catchesPacket(NO_DELAY))
                        .mapToInt(Layer::severity)
                        .sum();

        var lowestSafeDelay =
                IntStream.range(NO_DELAY, Integer.MAX_VALUE)
                        .filter(delay ->
                                layers.stream().noneMatch(layer -> layer.catchesPacket(delay)))
                        .findFirst()
                        .orElseThrow();

        return new PuzzleOutput<>(tripSeverity, lowestSafeDelay);
    }
}
