package com.gotreaux.aoc.puzzles.year2026.day11;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.range.Range;
import java.util.List;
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
    public long applyAsLong(long operand) {
        return condition == null || condition.test(operand)
                ? operation.apply(operand, this.operand)
                : operand;
    }

    List<Range> preimage(Range outputs) {
        if (condition == null) {
            return List.of(operation.invert(outputs, operand));
        }

        var transformed = condition.satisfying(operation.invert(outputs, operand));
        var untouched = condition.violating(outputs);

        return Stream.concat(transformed.stream(), untouched.stream()).toList();
    }
}
