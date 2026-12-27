package com.gotreaux.aoc.puzzles.year2016.day14;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.crypto.Hasher;
import org.springframework.stereotype.Component;

@Component
public class OneTimePadPuzzle extends Puzzle {

    private static final int KEY_COUNT = 64;
    private static final int LOOKAHEAD_WINDOW = 1000;
    private static final int STRETCHED_ROUNDS = 2017;

    public OneTimePadPuzzle() {
        super(2016, 14);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var salt = inputReader.getInputString().strip();
        var hasher = Hasher.md5();

        var standardPad = new OneTimePad(index -> hasher.hash(salt + index), LOOKAHEAD_WINDOW);
        var stretchedPad =
                new OneTimePad(
                        index -> hasher.hash(salt + index, STRETCHED_ROUNDS), LOOKAHEAD_WINDOW);

        var indexOf64thKey = standardPad.findKeyIndex(KEY_COUNT);
        var indexOf64thStretchedKey = stretchedPad.findKeyIndex(KEY_COUNT);

        return new PuzzleOutput<>(indexOf64thKey, indexOf64thStretchedKey);
    }
}
