package com.gotreaux.aoc.utils.vm.registers;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.LongStream;

@SuppressWarnings("EnumOrdinal")
final class EnumRegisters<R extends Enum<R>> implements Registers<R> {

    private final long[] values;

    EnumRegisters(Class<R> registerClass) {
        this.values = new long[registerClass.getEnumConstants().length];
    }

    EnumRegisters(Class<R> registerClass, Map<R, Long> initialValues) {
        this(registerClass);
        initialValues.forEach(this::set);
    }

    private EnumRegisters(long[] values) {
        this.values = values;
    }

    @Override
    public long get(R register) {
        return values[register.ordinal()];
    }

    @Override
    public void set(R register, long value) {
        values[register.ordinal()] = value;
    }

    @Override
    public LongStream values() {
        return Arrays.stream(values);
    }

    @Override
    public Registers<R> copy() {
        return new EnumRegisters<>(Arrays.copyOf(values, values.length));
    }
}
