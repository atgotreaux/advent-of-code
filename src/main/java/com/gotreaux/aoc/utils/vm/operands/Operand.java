package com.gotreaux.aoc.utils.vm.operands;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import com.gotreaux.aoc.utils.enums.LabeledEnum;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public sealed interface Operand<R> permits RegisterOperand, LiteralOperand {

    long resolve(Registers<R> registers);

    static <R> Operand<R> of(String token, Function<String, @Nullable R> registerParser) {
        var register = registerParser.apply(token);
        if (register != null) {
            return new RegisterOperand<>(register);
        }
        return new LiteralOperand<>(Long.parseLong(token));
    }

    static <R extends Enum<R> & LabeledEnum<Character>> Operand<R> of(
            String token, Class<R> registerClass) {
        return of(
                token,
                s -> s.length() == 1 ? EnumUtils.ofNullable(registerClass, s.charAt(0)) : null);
    }
}
