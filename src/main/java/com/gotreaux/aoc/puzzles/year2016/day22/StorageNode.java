package com.gotreaux.aoc.puzzles.year2016.day22;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.regex.PatternUtils;
import java.util.regex.Pattern;

record StorageNode(Point location, int used, int available) {

    private static final Pattern PATTERN =
            Pattern.compile(
                    "/dev/grid/node-x(?<x>\\d+)-y(?<y>\\d+)\\s+\\d+T\\s+(?<used>\\d+)T\\s+(?<available>\\d+)T\\s+\\d+%");

    static StorageNode of(CharSequence line) {
        var matcher = PatternUtils.requireMatch(PATTERN, line);

        var x = Integer.parseInt(matcher.group("x"));
        var y = Integer.parseInt(matcher.group("y"));
        var used = Integer.parseInt(matcher.group("used"));
        var available = Integer.parseInt(matcher.group("available"));

        return new StorageNode(new Point(x, y), used, available);
    }

    boolean isEmpty() {
        return used == 0;
    }

    boolean isViablePair(StorageNode other) {
        return !isEmpty() && !equals(other) && used <= other.available();
    }
}
