package com.gotreaux.aoc.utils.vm.registers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MapRegistersTest {

    @Test
    void missingRegisterDefaultsToZero() {
        var registers = Registers.<String>ofMap();

        assertEquals(0L, registers.get("missing"));
        assertEquals(0L, registers.values().count());
    }

    @Test
    void arithmeticAndValuesTrackWrittenRegisters() {
        var registers = Registers.<String>ofMap();

        registers.set("alpha", 5L);
        assertEquals(8L, registers.add("alpha", 3L));
        assertEquals(-1L, registers.decrement("beta"));
        assertEquals(16L, registers.multiply("alpha", 2L));
        assertEquals(16L, registers.get("alpha"));
        assertEquals(-1L, registers.get("beta"));
        assertArrayEquals(new long[] {-1L, 16L}, registers.values().sorted().toArray());
    }

    @Test
    void copyIsolatesMutations() {
        var original = Registers.<String>ofMap();
        original.set("a", 7L);
        var copy = original.copy();
        copy.set("a", 42L);

        assertEquals(7L, original.get("a"));
        assertEquals(42L, copy.get("a"));
    }
}
