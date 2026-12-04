package com.gotreaux.aoc.puzzles.year2026.day4;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.Collection;
import org.springframework.stereotype.Component;

@Component
public class PerilousPierPuzzle extends Puzzle {

    public PerilousPierPuzzle() {
        super(2026, 4);
    }

    @Override
    public PuzzleOutput<Integer, Integer> solve(InputReader inputReader) {
        var barcodes = inputReader.getInputStream().map(Barcode::of).toList();

        var sumOfRequiredInstructions =
                barcodes.stream().mapToInt(Barcode::shortestInstructionCount).sum();

        var giantInstructions =
                barcodes.stream().map(Barcode::instructions).flatMap(Collection::stream).toList();

        var giantBarcode = new Barcode(giantInstructions);

        return new PuzzleOutput<>(
                sumOfRequiredInstructions, giantBarcode.shortestInstructionCount());
    }
}
