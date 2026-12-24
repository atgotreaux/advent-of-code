package com.gotreaux.aoc.utils.vm.operands;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.vm.TestRegister;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class OperandTest {

    @ParameterizedTest
    @MethodSource("provideOfCharLabeled")
    void ofCharLabeled(String token, Operand<TestRegister> expected) {
        assertEquals(expected, Operand.of(token, TestRegister.class));
    }

    @Test
    void ofCustomParser() {
        var registerOperand = Operand.of("rx", s -> "rx".equals(s) ? s : null);
        var literalOperand = Operand.of("-42", s -> "rx".equals(s) ? s : null);

        assertEquals(new RegisterOperand<>("rx"), registerOperand);
        assertEquals(new LiteralOperand<>(-42L), literalOperand);
    }

    @Test
    void resolveReadsRegisterOrLiteral() {
        var registers = Registers.ofEnum(TestRegister.class, Map.of(TestRegister.B, 99L));

        assertEquals(99L, new RegisterOperand<>(TestRegister.B).resolve(registers));
        assertEquals(-7L, new LiteralOperand<TestRegister>(-7L).resolve(registers));
    }

    @ParameterizedTest
    @MethodSource("provideInvalidTokens")
    void throwsOnInvalidToken(String token) {
        assertThrows(NumberFormatException.class, () -> Operand.of(token, TestRegister.class));
    }

    private static Stream<Arguments> provideOfCharLabeled() {
        return Stream.of(
                Arguments.of("a", new RegisterOperand<>(TestRegister.A)),
                Arguments.of("b", new RegisterOperand<>(TestRegister.B)),
                Arguments.of("c", new RegisterOperand<>(TestRegister.C)),
                Arguments.of("0", new LiteralOperand<TestRegister>(0L)),
                Arguments.of("41", new LiteralOperand<TestRegister>(41L)),
                Arguments.of("-12", new LiteralOperand<TestRegister>(-12L)));
    }

    private static Stream<Arguments> provideInvalidTokens() {
        return Stream.of(Arguments.of(""), Arguments.of("z"), Arguments.of("ab"));
    }
}
