package com.gotreaux.aoc.puzzles.year2016.day16;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class DragonChecksumPuzzle extends Puzzle {

    private static final int FIRST_DISK_LENGTH = 272;
    private static final int SECOND_DISK_LENGTH = 35_651_584;

    public DragonChecksumPuzzle() {
        super(2016, 16);
    }

    @Override
    public PuzzleOutput<String, String> solve(InputReader inputReader) {
        var input = inputReader.getInputString();

        var dragonCurve = new DragonCurve(input);

        var firstDisk = new Disk(FIRST_DISK_LENGTH);
        var secondDisk = new Disk(SECOND_DISK_LENGTH);

        return new PuzzleOutput<>(
                firstDisk.checksum(dragonCurve::bitAt), secondDisk.checksum(dragonCurve::bitAt));
    }
}
