package com.gotreaux.aoc.puzzles.year2020.day6;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class CustomCustomsPuzzle extends Puzzle {

    public CustomCustomsPuzzle() {
        super(2020, 6);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var passengerGroups =
                inputReader.getInputGroups().stream().map(PassengerGroup::new).toList();

        var sumOfAnyoneDeclared =
                passengerGroups.stream().mapToLong(PassengerGroup::anyoneDeclared).sum();

        var sumOfEveryoneDeclared =
                passengerGroups.stream().mapToLong(PassengerGroup::everyoneDeclared).sum();

        return new PuzzleOutput<>(sumOfAnyoneDeclared, sumOfEveryoneDeclared);
    }
}
