package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class PeacefulParlorPuzzle extends Puzzle {

    public PeacefulParlorPuzzle() {
        super(2026, 9);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var partiallyRepaired = Mainboard.of(inputReader.getInputList()).deduceTraces();

        var fullyRepaired = partiallyRepaired.closeCircuit();

        return new PuzzleOutput<>(partiallyRepaired.getPrintTime(), fullyRepaired.getPrintTime());
    }
}
