package com.gotreaux.aoc.puzzles.year2016.day22;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class GridComputingPuzzle extends Puzzle {

    private static final String NODE_PREFIX = "/dev/grid/";

    public GridComputingPuzzle() {
        super(2016, 22);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var nodes =
                inputReader
                        .getInputStream()
                        .filter(line -> line.startsWith(NODE_PREFIX))
                        .map(StorageNode::of)
                        .toList();

        var cluster = new StorageCluster(nodes);

        return new PuzzleOutput<>(cluster.numberOfViablePairs(), cluster.fewestStepsToAccessGoal());
    }
}
