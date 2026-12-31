package com.gotreaux.aoc.utils.vm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.UnaryOperator;

public final class Program<R> {

    private final List<Instruction<R>> instructions;

    Program(Collection<? extends Instruction<R>> instructions) {
        this.instructions = new ArrayList<>(instructions);
    }

    boolean contains(long index) {
        return index >= 0 && index < instructions.size();
    }

    Instruction<R> get(int index) {
        return instructions.get(index);
    }

    public List<Instruction<R>> slice(int fromIndex, int toIndex) {
        return fromIndex >= 0 && fromIndex <= toIndex && toIndex <= instructions.size()
                ? List.copyOf(instructions.subList(fromIndex, toIndex))
                : List.of();
    }

    public void replace(long index, UnaryOperator<Instruction<R>> replacement) {
        if (contains(index)) {
            var position = Math.toIntExact(index);
            instructions.set(position, replacement.apply(instructions.get(position)));
        }
    }
}
