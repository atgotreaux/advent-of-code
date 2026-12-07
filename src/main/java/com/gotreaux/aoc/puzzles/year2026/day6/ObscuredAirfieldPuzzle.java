package com.gotreaux.aoc.puzzles.year2026.day6;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import com.gotreaux.aoc.utils.cartesian.Point;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class ObscuredAirfieldPuzzle extends Puzzle {

    private static final int TARGET_LIGHT_ID = 2026;
    private static final int EXAMPLE_TARGET_LIGHT_ID = 7;
    private static final Map<Integer, Point> ANCHORS =
            Map.of(
                    1, new Point(47, 30),
                    2, new Point(29, 59),
                    3, new Point(56, 35));
    private static final Map<Integer, Point> EXAMPLE_ANCHORS =
            Map.of(
                    1, new Point(11, 20),
                    2, new Point(10, 22),
                    3, new Point(12, 20));

    public ObscuredAirfieldPuzzle() {
        super(2026, 6);
    }

    @Override
    public PuzzleOutput<Integer, String> solve(InputReader inputReader) {
        var lights = inputReader.getInputStream().map(Light::of).toList();

        var lightingGrid = LightingGrid.of(lights);

        var middleLightId = lightingGrid.getMiddleLightId();

        var actualInput = lightingGrid.containsLight(TARGET_LIGHT_ID);
        var anchors = actualInput ? ANCHORS : EXAMPLE_ANCHORS;
        var targetLightId = actualInput ? TARGET_LIGHT_ID : EXAMPLE_TARGET_LIGHT_ID;

        var targetCoordinates = lightingGrid.orient(anchors).getPosition(targetLightId);
        var formattedCoordinates = "%d,%d".formatted(targetCoordinates.x(), targetCoordinates.y());

        return new PuzzleOutput<>(middleLightId, formattedCoordinates);
    }
}
