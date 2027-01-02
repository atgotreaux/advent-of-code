package com.gotreaux.aoc.puzzles.year2017.day12;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.graph.DisjointSet;

import java.util.Collection;
import org.springframework.stereotype.Component;

@Component
public class DigitalPlumberPuzzle extends Puzzle {

    private static final int TARGET_PROGRAM = 0;

    public DigitalPlumberPuzzle() {
        super(2017, 12);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var programs = inputReader.getInputStream().map(Program::of).toList();

        var groups = new DisjointSet<>(programs.stream().map(Program::id).toList());
        programs.stream().map(Program::pipes).flatMap(Collection::stream).forEach(groups::union);

        var programsInGroupWithZero = groups.getRank(TARGET_PROGRAM);
        var totalGroups = groups.getRankCount();

        return new PuzzleOutput<>(programsInGroupWithZero, totalGroups);
    }
}
