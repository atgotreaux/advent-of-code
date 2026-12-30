package com.gotreaux.aoc.puzzles.year2019.day4;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.range.Range;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import org.springframework.stereotype.Component;

@Component
public class SecureContainerPuzzle extends Puzzle {

    public SecureContainerPuzzle() {
        super(2019, 4);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        Predicate<String> adjacentDigits =
                s ->
                        IntStream.range(0, s.length() - 1)
                                .anyMatch(i -> s.charAt(i) == s.charAt(i + 1));
        Predicate<String> increasingDigits =
                s ->
                        IntStream.range(0, s.length() - 1)
                                .noneMatch(i -> s.codePointAt(i) > s.codePointAt(i + 1));
        Predicate<String> digitPair =
                s ->
                        s.chars()
                                .boxed()
                                .collect(groupingBy(identity(), counting()))
                                .containsValue(2L);

        var increasingPasswords =
                Range.of(inputReader.getInputString()).stream()
                        .mapToObj(Long::toString)
                        .filter(increasingDigits)
                        .toList();

        var validPasswords = increasingPasswords.stream().filter(adjacentDigits).count();
        var validPasswordsNoLargerGroups = increasingPasswords.stream().filter(digitPair).count();

        return new PuzzleOutput<>(validPasswords, validPasswordsNoLargerGroups);
    }
}
