package com.gotreaux.aoc.puzzles.year2023.day8;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.cartesian.RelativeDirection;
import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class HauntedWastelandPuzzle extends Puzzle {

    private static final Pattern NODE_DELIM = Pattern.compile(", ");

    public HauntedWastelandPuzzle() {
        super(2023, 8);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var groups = inputReader.getInputGroups();

        Collection<RelativeDirection> directions = new ArrayList<>();
        var directionLine = groups.getFirst().getFirst();
        for (var i = 0; i < directionLine.length(); i++) {
            directions.add(EnumUtils.of(RelativeDirection.class, directionLine.charAt(i)));
        }

        var nodes = groups.get(1).stream().map(HauntedWastelandPuzzle::parseNode).toList();

        var network = new Network(directions, nodes);

        var escapeWasteland =
                network.getStepsForNodes(
                        node -> "AAA".equals(node.position()),
                        node -> "ZZZ".equals(node.position()));

        var ghostsEscapeWasteland =
                network.getStepsForNodes(
                        node -> node.position().charAt(node.position().length() - 1) == 'A',
                        node -> node.position().charAt(node.position().length() - 1) == 'Z');

        return new PuzzleOutput<>(escapeWasteland, ghostsEscapeWasteland);
    }

    private static Node parseNode(String line) {
        var nodeParts = NODE_DELIM.split(line.replace(" = (", ", ").replace(")", ""));
        return new Node(nodeParts[0], nodeParts[1], nodeParts[2]);
    }
}
