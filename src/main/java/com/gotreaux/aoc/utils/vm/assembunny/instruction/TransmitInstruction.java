package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.OptionalLong;

record TransmitInstruction(Operand<Register> signal) implements AssembunnyInstruction {

    static final String LABEL = "out";

    static TransmitInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new TransmitInstruction(tokens.parse(1, token -> Operand.of(token, Register.class)));
    }

    @Override
    public OptionalLong output(Registers<Register> registers) {
        return OptionalLong.of(signal.resolve(registers));
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new IncrementInstruction(signal);
    }
}
