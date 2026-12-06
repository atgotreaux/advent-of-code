package com.gotreaux.aoc.puzzles.year2026.day5;

import com.gotreaux.aoc.puzzles.year2026.day5.button.Button;
import com.gotreaux.aoc.utils.graph.BFS;
import java.util.List;
import java.util.Set;

record Microwave(List<Button> buttons) {

    Microwave {
        if (buttons.isEmpty()) {
            throw new IllegalArgumentException("Microwave must have at least one button");
        }
    }

    Set<Integer> reachableCookTimes(int maxPresses) {
        if (maxPresses < 0) {
            throw new IllegalArgumentException("Max presses must be non-negative: " + maxPresses);
        }

        var bfs = new BFS<Integer>(screen -> nextCookTimes(screen, Integer.MAX_VALUE));

        return Set.copyOf(bfs.getDistances(0, maxPresses).keySet());
    }

    Set<Integer> allReachableCookTimes(int maxDisplayValue) {
        if (maxDisplayValue < 0) {
            throw new IllegalArgumentException(
                    "Max display value must be non-negative: " + maxDisplayValue);
        }

        var bfs = new BFS<Integer>(screen -> nextCookTimes(screen, maxDisplayValue));

        return Set.copyOf(bfs.getDistances(0).keySet());
    }

    private List<Integer> nextCookTimes(int screen, int maxDisplayValue) {
        return buttons.stream()
                .map(button -> button.press(screen))
                .filter(next -> next <= maxDisplayValue)
                .toList();
    }
}
