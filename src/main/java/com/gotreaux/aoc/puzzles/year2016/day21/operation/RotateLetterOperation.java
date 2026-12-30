package com.gotreaux.aoc.puzzles.year2016.day21.operation;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.text.StringUtils;
import java.util.stream.IntStream;

record RotateLetterOperation(String letter) implements Operation {

    static final String LABEL = "rotate based";

    private static final int BASE_STEPS = 1;
    private static final int ADDITIONAL_STEP_INDEX = 4;

    static RotateLetterOperation of(String line) {
        var tokens = Tokens.splitExact(line, " ", 7);

        return new RotateLetterOperation(tokens.get(6));
    }

    @Override
    public String apply(String password) {
        var index = password.indexOf(letter);
        if (index < 0) {
            throw new IllegalArgumentException(
                    "Letter '%s' not found in: %s".formatted(letter, password));
        }

        var additionalSteps = index >= ADDITIONAL_STEP_INDEX ? 1 : 0;

        return StringUtils.rotate(password, BASE_STEPS + index + additionalSteps);
    }

    @Override
    public String undo(String password) {
        return IntStream.range(0, password.length())
                .mapToObj(steps -> StringUtils.rotate(password, -steps))
                .filter(candidate -> apply(candidate).equals(password))
                .findFirst()
                .orElseThrow();
    }
}
