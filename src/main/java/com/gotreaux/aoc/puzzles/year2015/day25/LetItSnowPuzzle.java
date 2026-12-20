package com.gotreaux.aoc.puzzles.year2015.day25;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.math.BigInteger;
import org.springframework.stereotype.Component;

@Component
public class LetItSnowPuzzle extends Puzzle {

    static final BigInteger FIRST_CODE = BigInteger.valueOf(20151125L);
    static final BigInteger MULTIPLIER = BigInteger.valueOf(252533L);
    static final BigInteger MODULUS = BigInteger.valueOf(33554393L);

    public LetItSnowPuzzle() {
        super(2015, 25);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var position = CodePosition.of(input);

        var machine = new Machine(FIRST_CODE, MULTIPLIER, MODULUS);

        return new PuzzleOutput<>(machine.messageAt(position), 0L);
    }
}
