package com.gotreaux.aoc.utils.vm.operands;

import com.gotreaux.aoc.utils.vm.registers.Registers;

public record LiteralOperand<R>(long value) implements Operand<R> {

    @Override
    public long resolve(Registers<R> registers) {
        return value;
    }
}
