package com.gotreaux.aoc.puzzles.year2022.day5;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.springframework.stereotype.Component;

@Component
public class SupplyStacksPuzzle extends Puzzle {

    public SupplyStacksPuzzle() {
        super(2022, 5);
    }

    @Override
    public PuzzleOutput<String, String> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();
        var drawing = groups.getFirst();

        Map<Integer, Deque<Character>> stacks = new HashMap<>();
        var scanner = new Scanner(drawing.getLast());
        while (scanner.hasNextInt()) {
            stacks.put(scanner.nextInt(), new ArrayDeque<>());
        }
        scanner.close();

        for (var lineIndex = drawing.size() - 2; lineIndex >= 0; lineIndex--) {
            var line = drawing.get(lineIndex);
            var stackIndex = 1;
            for (var entry : stacks.entrySet()) {
                var c = line.charAt(stackIndex);
                if (Character.isLetter(c)) {
                    entry.getValue().push(c);
                }

                stackIndex += 4;
                if (stackIndex >= line.length()) {
                    break;
                }
            }
        }

        var procedures = groups.get(1).stream().map(SupplyStacksPuzzle::parseProcedure).toList();

        CrateMover crateMover9000 = new CrateMover9000(stacks);
        CrateMover crateMover9001 = new CrateMover9001(stacks);

        for (var procedure : procedures) {
            crateMover9000.operate(procedure);
            crateMover9001.operate(procedure);
        }

        return new PuzzleOutput<>(crateMover9000.getMessage(), crateMover9001.getMessage());
    }

    private static RearrangeProcedure parseProcedure(String line) {
        var procedureParts = line.split(" ");

        var operationCount = Integer.parseInt(procedureParts[1]);
        var from = Integer.parseInt(procedureParts[3]);
        var to = Integer.parseInt(procedureParts[5]);

        return new RearrangeProcedure(operationCount, from, to);
    }
}
