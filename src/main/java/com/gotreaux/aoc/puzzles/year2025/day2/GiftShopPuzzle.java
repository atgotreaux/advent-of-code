package com.gotreaux.aoc.puzzles.year2025.day2;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.range.Range;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.LongPredicate;
import org.springframework.stereotype.Component;

@Component
public class GiftShopPuzzle extends Puzzle {

    public GiftShopPuzzle() {
        super(2025, 2);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var productRanges =
                Arrays.stream(inputReader.getInputString().split(",")).map(Range::of).toList();

        return new PuzzleOutput<>(
                sumOfInvalidIds(productRanges, new SequenceRepeatsExactlyTwice()),
                sumOfInvalidIds(productRanges, new SequenceRepeatsAtLeastTwice()));
    }

    private static long sumOfInvalidIds(Collection<Range> productRanges, LongPredicate invalid) {
        return productRanges.stream().flatMapToLong(Range::stream).filter(invalid).sum();
    }
}
