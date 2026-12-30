package com.gotreaux.aoc.puzzles.year2022.day4;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.range.Range;
import org.springframework.stereotype.Component;

@Component
public class CampCleanupPuzzle extends Puzzle {

    public CampCleanupPuzzle() {
        super(2022, 4);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var numberOfAssignmentsContained = 0;
        var numberOfAssignmentsOverlapping = 0;

        for (var line : inputReader.getInputList()) {
            var assignments = Tokens.splitExact(line, ",", 2);
            var first = Range.of(assignments.get(0));
            var second = Range.of(assignments.get(1));

            if (first.contains(second) || second.contains(first)) {
                numberOfAssignmentsContained++;
            }
            if (first.overlaps(second)) {
                numberOfAssignmentsOverlapping++;
            }
        }

        return new PuzzleOutput<>(numberOfAssignmentsContained, numberOfAssignmentsOverlapping);
    }
}
