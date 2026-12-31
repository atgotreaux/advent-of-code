package com.gotreaux.aoc.utils.vm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ProgramTest {

    @Test
    void slice() {
        Instruction<TestRegister> first = new Instruction<TestRegister>() {};
        Instruction<TestRegister> second = new Instruction<>() {};
        Instruction<TestRegister> third = new Instruction<>() {};
        var program = new Program<>(List.of(first, second, third));

        assertEquals(List.of(first, second), program.slice(0, 2));
        assertEquals(List.of(second), program.slice(1, 2));
        assertEquals(List.of(second, third), program.slice(1, 3));
    }

    @ParameterizedTest
    @CsvSource({"-1, 1", "0, 3", "2, 3", "2, 1", "1, 1"})
    void sliceWithInvalidOrEmptyRangeIsEmpty(int fromIndex, int toIndex) {
        Instruction<TestRegister> instruction = new Instruction<>() {};
        var program = new Program<>(List.of(instruction, instruction));

        assertEquals(List.of(), program.slice(fromIndex, toIndex));
    }

    @Test
    void replace() {
        Instruction<TestRegister> first = new Instruction<>() {};
        Instruction<TestRegister> second = new Instruction<>() {};
        Instruction<TestRegister> replacement = new Instruction<>() {};
        var program = new Program<>(List.of(first, second));

        program.replace(1L, _ -> replacement);

        assertSame(first, program.get(0));
        assertSame(replacement, program.get(1));
    }

    @ParameterizedTest
    @ValueSource(longs = {Long.MIN_VALUE, -1L, 1L, Long.MAX_VALUE})
    void replaceOutsideProgramDoesNothing(long index) {
        Instruction<TestRegister> original = new Instruction<>() {};
        Instruction<TestRegister> replacement = new Instruction<>() {};
        var program = new Program<>(List.of(original));

        program.replace(index, _ -> replacement);

        assertSame(original, program.get(0));
    }
}
