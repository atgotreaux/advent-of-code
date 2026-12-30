package com.gotreaux.aoc.puzzles.year2016.day20;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import org.springframework.stereotype.Component;

@Component
public class FirewallRulesPuzzle extends Puzzle {

    private static final Range ADDRESSES = new Range(0L, 4_294_967_295L);

    public FirewallRulesPuzzle() {
        super(2016, 20);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var blocked = RangeSet.of(inputReader.getInputStream().map(Range::of).toList());

        var firewall = Firewall.of(blocked, ADDRESSES);

        return new PuzzleOutput<>(
                firewall.lowestAllowedAddress(), firewall.numberOfAllowedAddresses());
    }
}
