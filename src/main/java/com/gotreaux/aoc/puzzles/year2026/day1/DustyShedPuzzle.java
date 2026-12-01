package com.gotreaux.aoc.puzzles.year2026.day1;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class DustyShedPuzzle extends Puzzle {

    private static final int ID_COUNT = 3;

    public DustyShedPuzzle() {
        super(2026, 1);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var containerFrequencies =
                inputReader
                        .getInputStream()
                        .map(Integer::parseInt)
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        var productOfMostFrequentIds =
                productOfFrequencies(containerFrequencies, Comparator.reverseOrder());

        var productOfLeastFrequentIds =
                productOfFrequencies(containerFrequencies, Comparator.naturalOrder());

        return new PuzzleOutput<>(productOfMostFrequentIds, productOfLeastFrequentIds);
    }

    private static int productOfFrequencies(
            Map<Integer, Long> frequencies, Comparator<Long> comparator) {
        return frequencies.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(comparator))
                .limit(ID_COUNT)
                .map(Map.Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }
}
