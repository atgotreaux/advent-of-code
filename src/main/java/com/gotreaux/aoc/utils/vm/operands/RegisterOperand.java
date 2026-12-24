package com.gotreaux.aoc.utils.vm.operands;

import com.gotreaux.aoc.utils.vm.registers.Registers;

public record RegisterOperand<R>(R register) implements Operand<R> {

    @Override
    public long resolve(Registers<R> registers) {
        return registers.get(register);
    }
}
