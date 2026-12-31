package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record CopyInstruction(Operand<Register> source, Operand<Register> target)
        implements AssembunnyInstruction {

    static final String LABEL = "cpy";

    static CopyInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);
        tokens.requireToken(0, LABEL);

        return new CopyInstruction(
                tokens.parse(1, token -> Operand.of(token, Register.class)),
                new RegisterOperand<>(tokens.getCharEnum(2, Register.class)));
    }

    @Override
    public void execute(Registers<Register> registers) {
        if (target instanceof RegisterOperand<Register>(var register)) {
            registers.set(register, source.resolve(registers));
        }
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new JumpNotZeroInstruction(source, target);
    }
}
