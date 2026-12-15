package com.gotreaux.aoc.puzzles.year2026.day12;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class UnfathomableWorkshopPuzzle extends Puzzle {

    private static final char WORKSHOP = 'T';
    private static final int RECURSIVE_EXPANSIONS = 8;

    public UnfathomableWorkshopPuzzle() {
        super(2026, 12);
    }

    @Override
    public PuzzleOutput<Long, Integer> solve(InputReader inputReader) {
        var schematic = Schematic.of(inputReader.getInputGroups());

        var fewestStepsToReceivingDepartment =
                schematic.fewestSteps(WORKSHOP, RECURSIVE_EXPANSIONS);

        return new PuzzleOutput<>(fewestStepsToReceivingDepartment, 0);
    }
}
