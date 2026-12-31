package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Program;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record ToggleInstruction(Operand<Register> offset) implements AssembunnyInstruction {

    static final String LABEL = "tgl";

    static ToggleInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 2);
        tokens.requireToken(0, LABEL);

        return new ToggleInstruction(tokens.parse(1, token -> Operand.of(token, Register.class)));
    }

    @Override
    public void execute(
            Program<Register> program, int instructionPointer, Registers<Register> registers) {
        var target = Math.addExact(instructionPointer, offset.resolve(registers));

        program.replace(
                target,
                instruction ->
                        instruction instanceof AssembunnyInstruction assembunny
                                ? assembunny.toggle()
                                : instruction);
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new IncrementInstruction(offset);
    }
}
