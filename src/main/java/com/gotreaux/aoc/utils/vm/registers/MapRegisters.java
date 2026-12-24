package com.gotreaux.aoc.utils.vm.registers;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.LongStream;

final class MapRegisters<R> implements Registers<R> {

    private final Map<R, Long> values;

    MapRegisters() {
        values = new HashMap<>();
    }

    private MapRegisters(Map<R, Long> values) {
        this.values = new HashMap<>(values);
    }

    @Override
    public long get(R register) {
        return values.getOrDefault(register, 0L);
    }

    @Override
    public void set(R register, long value) {
        values.put(register, value);
    }

    @Override
    public LongStream values() {
        return values.values().stream().mapToLong(Long::longValue);
    }

    @Override
    public Registers<R> copy() {
        return new MapRegisters<>(values);
    }
}
