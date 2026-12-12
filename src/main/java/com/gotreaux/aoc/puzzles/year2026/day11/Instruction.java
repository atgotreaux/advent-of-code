package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.util.function.LongUnaryOperator;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;

record Instruction(Operation operation, long operand, @Nullable Condition condition)
        implements LongUnaryOperator {

    private static final Pattern INSTRUCTION_PATTERN =
            Pattern.compile(
                    "acc = (?:acc \\+ (?<addend>-?\\d+)|(?<minuend>-?\\d+) - acc)"
                            + "(?: if acc (?<comparison>[<>]) (?<threshold>-?\\d+))?");

    static Instruction of(CharSequence line) {
        var matcher = INSTRUCTION_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid instruction: " + line);
        }

        Operation operation;
        long operand;
        var addend = matcher.group("addend");
        if (addend == null) {
            operation = Operation.SUBTRACT_FROM;
            operand = Long.parseLong(matcher.group("minuend"));
        } else {
            operation = Operation.ADD;
            operand = Long.parseLong(addend);
        }

        var comparison = matcher.group("comparison");
        var condition =
                comparison == null
                        ? null
                        : new Condition(
                                EnumUtils.of(Comparison.class, comparison),
                                Long.parseLong(matcher.group("threshold")));

        return new Instruction(operation, operand, condition);
    }

    @Override
    public long applyAsLong(long acc) {
        return condition == null || condition.test(acc) ? operation.apply(acc, operand) : acc;
    }

    Stream<Interval> preimage(Interval outputs) {
        if (condition == null) {
            return Stream.of(operation.invert(outputs, operand));
        }

        var transformed = condition.satisfying(operation.invert(outputs, operand));
        var untouched = condition.violating(outputs);
        return Stream.concat(transformed.stream(), untouched.stream());
    }
}
