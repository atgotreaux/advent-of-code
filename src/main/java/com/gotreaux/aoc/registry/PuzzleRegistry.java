package com.gotreaux.aoc.registry;

import com.gotreaux.aoc.exceptions.NoSuchPuzzleException;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class PuzzleRegistry {

    private final List<Puzzle> puzzles;
    private final Map<PuzzleKey, Puzzle> puzzleMap;

    PuzzleRegistry(List<Puzzle> puzzles) {
        this.puzzles =
                puzzles.stream()
                        .sorted(
                                Comparator.comparingInt(Puzzle::getYear)
                                        .thenComparingInt(Puzzle::getDay))
                        .toList();
        puzzleMap =
                puzzles.stream()
                        .collect(Collectors.toUnmodifiableMap(PuzzleKey::of, Function.identity()));
    }

    public Puzzle getPuzzle(int year, int day) {
        var key = new PuzzleKey(year, day);

        return Optional.ofNullable(puzzleMap.get(key))
                .orElseThrow(() -> new NoSuchPuzzleException(year, day));
    }

    public List<Puzzle> getPuzzles() {
        return List.copyOf(puzzles);
    }

    public Puzzle getRandomPuzzle() {
        if (puzzleMap.isEmpty()) {
            throw new IllegalStateException("No Puzzle beans were discovered.");
        }
        return puzzles.get(ThreadLocalRandom.current().nextInt(puzzles.size()));
    }
}
