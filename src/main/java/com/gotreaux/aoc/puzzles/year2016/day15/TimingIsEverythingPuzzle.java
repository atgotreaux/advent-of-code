package com.gotreaux.aoc.puzzles.year2016.day15;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.stream.Stream;
import org.springframework.stereotype.Component;

@Component
public class TimingIsEverythingPuzzle extends Puzzle {

    private static final Disc EXTRA_DISC = new Disc(11, 0);

    public TimingIsEverythingPuzzle() {
        super(2016, 15);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var discs = inputReader.getInputStream().map(Disc::of).toList();
        var sculpture = new Sculpture(discs);

        var expandedDiscs = Stream.concat(discs.stream(), Stream.of(EXTRA_DISC)).toList();
        var expandedSculpture = new Sculpture(expandedDiscs);

        return new PuzzleOutput<>(
                sculpture.firstCapsulePressTime(), expandedSculpture.firstCapsulePressTime());
    }
}
