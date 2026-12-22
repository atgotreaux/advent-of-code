package com.gotreaux.aoc.puzzles.year2016.day10;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.function.Function;
import java.util.stream.Collectors;

record Factory(Map<Integer, Instruction> instructions, List<Delivery> deliveries) {

    static Factory of(Collection<String> lines) {
        var invalidLines =
                lines.stream()
                        .filter(line ->
                                !Instruction.PATTERN.matcher(line).matches()
                                        && !Delivery.PATTERN.matcher(line).matches())
                        .toList();
        if (!invalidLines.isEmpty()) {
            throw new IllegalArgumentException("Invalid lines: " + invalidLines);
        }

        var instructions =
                lines.stream()
                        .filter(line -> Instruction.PATTERN.matcher(line).matches())
                        .map(Instruction::of)
                        .collect(Collectors.toMap(Instruction::id, Function.identity()));

        var deliveries =
                lines.stream()
                        .filter(line -> Delivery.PATTERN.matcher(line).matches())
                        .map(Delivery::of)
                        .toList();

        return new Factory(instructions, deliveries);
    }

    Result run() {
        List<Comparison> comparisons = new ArrayList<>();
        Map<Integer, Integer> outputs = new HashMap<>();

        Queue<Delivery> pending = new ArrayDeque<>(deliveries);
        Map<Integer, Integer> holding = new HashMap<>();
        while (!pending.isEmpty()) {
            var delivery = pending.remove();
            var id = delivery.destination().id();
            var chip = delivery.chip();

            if (delivery.destination().type() == DestinationType.OUTPUT) {
                outputs.put(id, chip);
                continue;
            }

            var held = holding.remove(id);
            if (held == null) {
                holding.put(id, chip);
                continue;
            }

            var instruction = instructions.get(id);
            if (instruction == null) {
                throw new IllegalStateException("No instruction found for id: " + id);
            }

            var low = Math.min(held, chip);
            var high = Math.max(held, chip);

            comparisons.add(new Comparison(id, low, high));
            pending.add(new Delivery(instruction.low(), low));
            pending.add(new Delivery(instruction.high(), high));
        }

        return new Result(comparisons, outputs);
    }
}
