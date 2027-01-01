package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class InstructionFactoryTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(String line, Class<? extends Instruction<Register>> expectedClass) {
        var instruction = InstructionFactory.of(line);

        assertInstanceOf(expectedClass, instruction);
    }

    @Test
    void throwsIfUnknownInstruction() {
        assertThrows(IllegalArgumentException.class, () -> InstructionFactory.of("nop a"));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("cpy 41 a", CopyInstruction.class),
                Arguments.of("cpy a b", CopyInstruction.class),
                Arguments.of("inc a", IncrementInstruction.class),
                Arguments.of("dec a", DecrementInstruction.class),
                Arguments.of("jnz a 2", JumpNotZeroInstruction.class),
                Arguments.of("jnz 1 -5", JumpNotZeroInstruction.class),
                Arguments.of("tgl a", ToggleInstruction.class),
                Arguments.of("tgl -2", ToggleInstruction.class),
                Arguments.of("out a", TransmitInstruction.class),
                Arguments.of("out 1", TransmitInstruction.class));
    }
}
