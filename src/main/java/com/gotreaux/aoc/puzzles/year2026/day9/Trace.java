package com.gotreaux.aoc.puzzles.year2026.day9;

import com.gotreaux.aoc.utils.enums.LabeledEnum;
import com.gotreaux.aoc.utils.matrix.Direction;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

enum Trace implements LabeledEnum<Character> {
    OBSTRUCTION('#', 0),
    DAMAGED('.', 0),
    VERTICAL('|', 2, Direction.NORTH, Direction.SOUTH),
    HORIZONTAL('-', 3, Direction.EAST, Direction.WEST),
    SOUTH_EAST('F', 5, Direction.SOUTH, Direction.EAST),
    SOUTH_WEST('7', 7, Direction.SOUTH, Direction.WEST),
    NORTH_EAST('L', 11, Direction.NORTH, Direction.EAST),
    NORTH_WEST('J', 13, Direction.NORTH, Direction.WEST);

    private final char label;
    private final int basePrintTime;

    @SuppressWarnings("ImmutableEnumChecker")
    private final Set<Direction> connections;

    Trace(char label, int basePrintTime, Direction... connections) {
        this.label = label;
        this.basePrintTime = basePrintTime;
        this.connections = Set.of(connections);
    }

    @Override
    public Character getLabel() {
        return label;
    }

    int getBasePrintTime() {
        return basePrintTime;
    }

    boolean connects(Direction direction) {
        return connections.contains(direction);
    }

    static Trace deduce(Collection<Direction> required, Collection<Direction> forbidden) {
        var candidates =
                Arrays.stream(values())
                        .filter(trace -> trace.matches(required, forbidden))
                        .toList();

        return candidates.size() == 1 ? candidates.getFirst() : DAMAGED;
    }

    private boolean matches(Collection<Direction> required, Collection<Direction> forbidden) {
        return !connections.isEmpty()
                && connections.containsAll(required)
                && Collections.disjoint(connections, forbidden);
    }
}
