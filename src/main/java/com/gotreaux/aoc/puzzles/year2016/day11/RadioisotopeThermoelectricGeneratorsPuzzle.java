package com.gotreaux.aoc.puzzles.year2016.day11;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class RadioisotopeThermoelectricGeneratorsPuzzle extends Puzzle {

    private static final Set<String> UNLISTED_ELEMENTS = Set.of("elerium", "dilithium");
    private static final Floor UNLISTED_PARTS =
            new Floor(Level.FIRST, UNLISTED_ELEMENTS, UNLISTED_ELEMENTS);

    public RadioisotopeThermoelectricGeneratorsPuzzle() {
        super(2016, 11);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var floors = inputReader.getInputStream().map(Floor::of).toList();
        var expandedFloors =
                floors.stream()
                        .map(floor ->
                                floor.level() == UNLISTED_PARTS.level()
                                        ? floor.merge(UNLISTED_PARTS)
                                        : floor)
                        .toList();

        return new PuzzleOutput<>(
                Facility.of(floors).minimumSteps(), Facility.of(expandedFloors).minimumSteps());
    }
}
