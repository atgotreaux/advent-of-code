package com.gotreaux.aoc.puzzles.year2015.day22;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.output.PuzzleOutput;
import com.gotreaux.aoc.puzzles.Puzzle;
import org.springframework.stereotype.Component;

@Component
public class WizardSimulator20xxPuzzle extends Puzzle {

    private static final int HIT_POINTS = 50;
    private static final int MANA = 500;

    public WizardSimulator20xxPuzzle() {
        super(2015, 22);
    }

    @Override
    public PuzzleOutput<Long, Long> solve(InputReader inputReader) {
        var input = inputReader.getInputList();

        var player = new Player(HIT_POINTS, MANA);
        var boss = Boss.of(input);
        var battle = Battle.of(player, boss);

        return new PuzzleOutput<>(
                battle.leastManaToWin(Difficulty.NORMAL), battle.leastManaToWin(Difficulty.HARD));
    }
}
