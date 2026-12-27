package com.gotreaux.aoc.puzzles.year2015.day4;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.crypto.Hasher;
import java.util.function.Predicate;
import org.springframework.stereotype.Component;

@Component
public class AdventCoinMiningPuzzle extends Puzzle {

    public AdventCoinMiningPuzzle() {
        super(2015, 4);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var input = inputReader.getInputString();
        var hasher = Hasher.md5();

        var partOne = findHashMatchingCondition(hasher, input, s -> s.startsWith("00000"));
        var partTwo = findHashMatchingCondition(hasher, input, s -> s.startsWith("000000"));

        return new PuzzleOutput<>(partOne, partTwo);
    }

    private static int findHashMatchingCondition(
            Hasher hasher, String secretKey, Predicate<String> condition) {
        var number = 0;
        while (true) {
            var hash = hasher.hash(secretKey + number);

            if (condition.test(hash)) {
                return number;
            }

            number++;
        }
    }
}
