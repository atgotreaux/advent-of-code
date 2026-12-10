package com.gotreaux.aoc.puzzles.year2026.day8;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class WordPassPuzzle extends Puzzle {

    private static final long PASSSWORD_START_OFFSET = 100_000_000_000_000L;

    public WordPassPuzzle() {
        super(2026, 8);
    }

    @Override
    public PuzzleOutput<String, String> solve(InputReader inputReader) {
        var passwordGenerator = PasswordGenerator.of(inputReader.getInputList());
        var shiftedPasswordGenerator = passwordGenerator.shiftStart(PASSSWORD_START_OFFSET);

        return new PuzzleOutput<>(
                passwordGenerator.generate(), shiftedPasswordGenerator.generate());
    }
}
