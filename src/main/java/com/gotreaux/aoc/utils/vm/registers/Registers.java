package com.gotreaux.aoc.utils.vm.registers;

import java.util.Map;
import java.util.function.LongUnaryOperator;
import java.util.stream.LongStream;

public interface Registers<R> {

    long get(R register);

    void set(R register, long value);

    LongStream values();

    Registers<R> copy();

    default long add(R register, long addend) {
        var updated = Math.addExact(get(register), addend);
        set(register, updated);
        return updated;
    }

    default long increment(R register) {
        var updated = Math.incrementExact(get(register));
        set(register, updated);
        return updated;
    }

    default long decrement(R register) {
        var updated = Math.decrementExact(get(register));
        set(register, updated);
        return updated;
    }

    default long multiply(R register, long factor) {
        var updated = Math.multiplyExact(get(register), factor);
        set(register, updated);
        return updated;
    }

    default long update(R register, LongUnaryOperator operator) {
        var updated = operator.applyAsLong(get(register));
        set(register, updated);
        return updated;
    }

    static <R extends Enum<R>> Registers<R> ofEnum(Class<R> registerClass) {
        return new EnumRegisters<>(registerClass);
    }

    static <R extends Enum<R>> Registers<R> ofEnum(
            Class<R> registerClass, Map<R, Long> initialValues) {
        return new EnumRegisters<>(registerClass, initialValues);
    }

    static <R> Registers<R> ofMap() {
        return new MapRegisters<>();
    }
}
