package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record IncrementInstruction(Operand<Register> target) implements AssembunnyInstruction {

    static final String LABEL = "inc";

    static IncrementInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new IncrementInstruction(
                new RegisterOperand<>(tokens.getCharEnum(1, Register.class)));
    }

    @Override
    public void execute(Registers<Register> registers) {
        if (target instanceof RegisterOperand<Register>(var register)) {
            registers.increment(register);
        }
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new DecrementInstruction(target);
    }
}
