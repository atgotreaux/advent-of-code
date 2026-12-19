package com.gotreaux.aoc.puzzles.year2015.day24;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class HangsBalancePuzzle extends Puzzle {

    private static final int PART_ONE_GROUP_COUNT = 3;
    private static final int PART_TWO_GROUP_COUNT = 4;

    public HangsBalancePuzzle() {
        super(2015, 24);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var packages = inputReader.getInputStream().map(Integer::parseInt).toList();

        var sleigh = new Sleigh(packages);

        return new PuzzleOutput<>(
                sleigh.idealQuantumEntanglement(PART_ONE_GROUP_COUNT),
                sleigh.idealQuantumEntanglement(PART_TWO_GROUP_COUNT));
    }
}
