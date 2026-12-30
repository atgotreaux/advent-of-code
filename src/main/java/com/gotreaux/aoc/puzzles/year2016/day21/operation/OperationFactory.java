package com.gotreaux.aoc.puzzles.year2016.day21.operation;

public final class OperationFactory {

    private OperationFactory() {}

    public static Operation of(String line) {
        return switch (line) {
            case String s when s.startsWith(SwapPositionOperation.LABEL) ->
                    SwapPositionOperation.of(s);
            case String s when s.startsWith(SwapLetterOperation.LABEL) -> SwapLetterOperation.of(s);
            case String s when s.startsWith(RotateLeftOperation.LABEL) -> RotateLeftOperation.of(s);
            case String s when s.startsWith(RotateRightOperation.LABEL) ->
                    RotateRightOperation.of(s);
            case String s when s.startsWith(RotateLetterOperation.LABEL) ->
                    RotateLetterOperation.of(s);
            case String s when s.startsWith(ReversePositionsOperation.LABEL) ->
                    ReversePositionsOperation.of(s);
            case String s when s.startsWith(MovePositionOperation.LABEL) ->
                    MovePositionOperation.of(s);
            default -> throw new IllegalArgumentException("Unknown operation: " + line);
        };
    }
}
