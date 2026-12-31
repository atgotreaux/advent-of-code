package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record DecrementInstruction(Operand<Register> target) implements AssembunnyInstruction {

    static final String LABEL = "dec";

    static DecrementInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new DecrementInstruction(
                new RegisterOperand<>(tokens.getCharEnum(1, Register.class)));
    }

    @Override
    public void execute(Registers<Register> registers) {
        if (target instanceof RegisterOperand<Register>(var register)) {
            registers.decrement(register);
        }
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new IncrementInstruction(target);
    }
}
