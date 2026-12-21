package com.gotreaux.aoc.puzzles.year2023.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;
import org.springframework.stereotype.Component;

@Component
public class SeedLocationPuzzle extends Puzzle {

    public SeedLocationPuzzle() {
        super(2023, 5);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        Collection<Long> seeds = new ArrayList<>();
        Collection<SeedRange> seedRanges = new ArrayList<>();
        var seedScanner = new Scanner(groups.getFirst().getFirst().replace("seeds: ", ""));
        while (seedScanner.hasNextLong()) {
            var seedStart = seedScanner.nextLong();
            var rangeLength = seedScanner.nextLong();
            seeds.add(seedStart);
            seeds.add(rangeLength);
            seedRanges.add(new SeedRange(seedStart, rangeLength));
        }
        seedScanner.close();

        var maps = groups.stream().skip(1).map(SeedLocationPuzzle::parseMap).toList();

        var almanac = new Almanac(maps);

        long lowestLocationNumber =
                seeds.stream().map(almanac::convert).min(Long::compare).orElseThrow();

        var lowestLocationNumberInRange =
                seedRanges.stream()
                        .flatMapToLong(SeedRange::range)
                        .map(almanac::convert)
                        .min()
                        .orElseThrow();

        return new PuzzleOutput<>(lowestLocationNumber, lowestLocationNumberInRange);
    }

    private static List<AlmanacRange> parseMap(List<String> group) {
        return group.stream().skip(1).map(SeedLocationPuzzle::parseRange).toList();
    }

    private static AlmanacRange parseRange(String line) {
        var scanner = new Scanner(line);
        var destinationRangeStart = scanner.nextLong();
        var sourceRangeStart = scanner.nextLong();
        var rangeLength = scanner.nextLong();
        scanner.close();

        return new AlmanacRange(destinationRangeStart, sourceRangeStart, rangeLength);
    }
}
