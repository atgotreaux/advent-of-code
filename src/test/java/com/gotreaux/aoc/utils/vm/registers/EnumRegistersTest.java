package com.gotreaux.aoc.utils.vm.registers;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.TestRegister;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EnumRegistersTest {

    @Test
    void defaultValuesAreZero() {
        var registers = Registers.ofEnum(TestRegister.class);

        assertEquals(0L, registers.get(TestRegister.A));
        assertEquals(0L, registers.get(TestRegister.B));
        assertEquals(0L, registers.get(TestRegister.C));
    }

    @Test
    void initialValuesSeedRegisters() {
        var registers =
                Registers.ofEnum(
                        TestRegister.class, Map.of(TestRegister.A, 10L, TestRegister.C, -5L));

        assertEquals(10L, registers.get(TestRegister.A));
        assertEquals(0L, registers.get(TestRegister.B));
        assertEquals(-5L, registers.get(TestRegister.C));
        assertArrayEquals(new long[] {10L, 0L, -5L}, registers.values().toArray());
    }

    @Test
    void arithmeticOperationsUpdateRegisters() {
        var registers = Registers.ofEnum(TestRegister.class);

        registers.set(TestRegister.A, 4L);
        assertEquals(7L, registers.add(TestRegister.A, 3L));
        assertEquals(8L, registers.increment(TestRegister.A));
        assertEquals(7L, registers.decrement(TestRegister.A));
        assertEquals(21L, registers.multiply(TestRegister.A, 3L));
        assertEquals(10L, registers.update(TestRegister.A, value -> value / 2L));
        assertEquals(10L, registers.get(TestRegister.A));
    }

    @Test
    void overflowThrowsArithmeticException() {
        var registers =
                Registers.ofEnum(
                        TestRegister.class,
                        Map.of(TestRegister.A, Long.MAX_VALUE, TestRegister.B, Long.MIN_VALUE));

        assertThrows(ArithmeticException.class, () -> registers.increment(TestRegister.A));
        assertThrows(ArithmeticException.class, () -> registers.add(TestRegister.A, 1L));
        assertThrows(ArithmeticException.class, () -> registers.multiply(TestRegister.A, 2L));
        assertThrows(ArithmeticException.class, () -> registers.decrement(TestRegister.B));
    }

    @Test
    void copyIsolatesMutations() {
        var original = Registers.ofEnum(TestRegister.class, Map.of(TestRegister.A, 5L));
        var copy = original.copy();
        copy.set(TestRegister.A, 99L);

        assertEquals(5L, original.get(TestRegister.A));
        assertEquals(99L, copy.get(TestRegister.A));
    }
}
