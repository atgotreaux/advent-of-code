package com.gotreaux.aoc.puzzles.year2023.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.math.NumberUtils;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import com.gotreaux.aoc.utils.regex.PatternUtils;
import java.util.Collection;
import java.util.List;
import java.util.stream.IntStream;
import org.springframework.stereotype.Component;

@Component
public class SeedLocationPuzzle extends Puzzle {

    private static final int SEED_RANGE_SIZE = 2;

    public SeedLocationPuzzle() {
        super(2023, 5);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        var seedLine = Tokens.splitExact(groups.getFirst().getFirst(), PatternUtils.COLON_SPACE, 2);
        var seedNumbers = NumberUtils.collect(seedLine.get(1), PatternUtils.ANY_WHITESPACE);

        var almanac = Almanac.of(groups.subList(1, groups.size()));

        return new PuzzleOutput<>(
                lowestLocationNumber(almanac, parseSeeds(seedNumbers)),
                lowestLocationNumber(almanac, parseSeedRanges(seedNumbers)));
    }

    private static RangeSet parseSeeds(Collection<Long> seedNumbers) {
        return RangeSet.of(seedNumbers.stream().map(Range::of).toList());
    }

    private static RangeSet parseSeedRanges(List<Long> seedNumbers) {
        return RangeSet.of(
                IntStream.iterate(0, i -> i < seedNumbers.size(), i -> i + SEED_RANGE_SIZE)
                        .mapToObj(i -> Range.ofSize(seedNumbers.get(i), seedNumbers.get(i + 1)))
                        .toList());
    }

    private static long lowestLocationNumber(Almanac almanac, RangeSet seeds) {
        return almanac.locationsOf(seeds).min();
    }
}
