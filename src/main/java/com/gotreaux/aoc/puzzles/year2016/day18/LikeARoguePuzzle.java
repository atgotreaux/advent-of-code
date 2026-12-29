package com.gotreaux.aoc.puzzles.year2016.day18;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class LikeARoguePuzzle extends Puzzle {

    private static final int FIRST_ROOM_ROWS = 40;
    private static final int SECOND_ROOM_ROWS = 400_000;

    public LikeARoguePuzzle() {
        super(2016, 18);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var firstRow = Row.of(input);

        var room = new Room(firstRow);

        return new PuzzleOutput<>(
                room.safeTiles(FIRST_ROOM_ROWS), room.safeTiles(SECOND_ROOM_ROWS));
    }
}
