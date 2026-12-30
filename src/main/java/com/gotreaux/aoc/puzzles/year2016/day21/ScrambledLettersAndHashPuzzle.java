package com.gotreaux.aoc.puzzles.year2016.day21;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.puzzles.year2016.day21.operation.OperationFactory;
import org.springframework.stereotype.Component;

@Component
public class ScrambledLettersAndHashPuzzle extends Puzzle {

    private static final String PASSWORD = "abcdefgh";
    private static final String SCRAMBLED_PASSWORD = "fbgdceah";

    public ScrambledLettersAndHashPuzzle() {
        super(2016, 21);
    }

    @Override
    public PuzzleOutput<String, String> solve(InputReader inputReader) {
        var operations = inputReader.getInputStream().map(OperationFactory::of).toList();

        var scrambler = new Scrambler(operations);

        return new PuzzleOutput<>(
                scrambler.scramble(PASSWORD), scrambler.unscramble(SCRAMBLED_PASSWORD));
    }
}
