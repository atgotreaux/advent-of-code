package com.gotreaux.aoc.puzzles.year2015.day23;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2015.day23.instruction.InstructionFactory;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class OpeningTuringLockPuzzle extends Puzzle {

    public OpeningTuringLockPuzzle() {
        super(2015, 23);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var instructions = inputReader.getInputStream().map(InstructionFactory::of).toList();

        var program = new Program(instructions);

        var firstResults = program.run(Map.of("a", 0, "b", 0));
        var secondResults = program.run(Map.of("a", 1, "b", 0));

        return new PuzzleOutput<>(firstResults.get("b"), secondResults.get("b"));
    }
}
