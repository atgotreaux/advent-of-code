package com.gotreaux.aoc.puzzles.year2016.day24;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class AirDuctSpelunkingPuzzle extends Puzzle {

    public AirDuctSpelunkingPuzzle() {
        super(2016, 24);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var ductMap = DuctMap.of(inputReader.getInputList());

        return new PuzzleOutput<>(ductMap.fewestSteps(), ductMap.fewestStepsWithReturn());
    }
}
