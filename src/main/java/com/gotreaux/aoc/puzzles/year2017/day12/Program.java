package com.gotreaux.aoc.puzzles.year2017.day12;

import com.gotreaux.aoc.utils.graph.edge.UnweightedEdge;
import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.regex.PatternUtils;
import java.util.Arrays;
import java.util.Collection;

record Program(int id, Collection<UnweightedEdge<Integer>> pipes) {

    static Program of(String line) {
        var tokens = Tokens.splitExact(line, " <-> ", 2);

        var id = tokens.getInt(0);

        var pipes =
                Arrays.stream(PatternUtils.COMMA_SPACE.split(tokens.get(1)))
                        .map(Integer::parseInt)
                        .map(neighbor -> new UnweightedEdge<>(id, neighbor))
                        .toList();

        return new Program(id, pipes);
    }
}
