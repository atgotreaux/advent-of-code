package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.parse.Tokens;
import com.gotreaux.aoc.utils.vm.Program;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.registers.Registers;

record JumpNotZeroInstruction(Operand<Register> condition, Operand<Register> offset)
        implements AssembunnyInstruction {

    static final String LABEL = "jnz";

    static JumpNotZeroInstruction of(String line) {
        var tokens = Tokens.splitExact(line, " ", 3);
        tokens.requireToken(0, LABEL);

        return new JumpNotZeroInstruction(
                tokens.parse(1, token -> Operand.of(token, Register.class)),
                tokens.parse(2, token -> Operand.of(token, Register.class)));
    }

    @Override
    public void execute(
            Program<Register> program, int instructionPointer, Registers<Register> registers) {
        if (offset.equals(MultiplicationLoop.OFFSET)) {
            var body =
                    program.slice(
                            instructionPointer - MultiplicationLoop.LENGTH, instructionPointer);

            MultiplicationLoop.of(body, condition).ifPresent(loop -> loop.complete(registers));
        }
    }

    @Override
    public int advance(int instructionPointer, Registers<Register> registers) {
        return condition.resolve(registers) != 0L
                ? Math.addExact(instructionPointer, Math.toIntExact(offset.resolve(registers)))
                : Math.incrementExact(instructionPointer);
    }

    @Override
    public AssembunnyInstruction toggle() {
        return new CopyInstruction(condition, offset);
    }
}
