package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.operands.LiteralOperand;
import com.gotreaux.aoc.utils.vm.operands.Operand;
import com.gotreaux.aoc.utils.vm.operands.RegisterOperand;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.List;
import java.util.Optional;

record MultiplicationLoop(
        Operand<Register> multiplicand,
        Register product,
        Register innerCounter,
        Register outerCounter) {

    static final int LENGTH = 5;
    static final Operand<Register> OFFSET = new LiteralOperand<>(-5L);

    private static final Operand<Register> INNER_OFFSET = new LiteralOperand<>(-2L);

    static Optional<MultiplicationLoop> of(
            List<Instruction<Register>> body, Operand<Register> condition) {
        if (body.size() == LENGTH
                && body.get(0)
                        instanceof
                        CopyInstruction(
                                var multiplicand,
                                RegisterOperand<Register>(var innerCounter))
                && body.get(1)
                        instanceof IncrementInstruction(RegisterOperand<Register>(var product))
                && condition instanceof RegisterOperand<Register>(var outerCounter)) {
            return Optional.of(
                            new MultiplicationLoop(
                                    multiplicand, product, innerCounter, outerCounter))
                    .filter(MultiplicationLoop::hasIndependentRegisters)
                    .filter(loop -> loop.body().equals(body));
        }

        return Optional.empty();
    }

    void complete(Registers<Register> registers) {
        var addend = multiplicand.resolve(registers);
        var passes = registers.get(outerCounter);

        if (addend > 0L && passes > 0L) {
            registers.add(product, Math.multiplyExact(addend, passes));
            registers.set(innerCounter, 0L);
            registers.set(outerCounter, 0L);
        }
    }

    private boolean hasIndependentRegisters() {
        return product != innerCounter
                && product != outerCounter
                && innerCounter != outerCounter
                && !multiplicand.equals(new RegisterOperand<>(product))
                && !multiplicand.equals(new RegisterOperand<>(innerCounter))
                && !multiplicand.equals(new RegisterOperand<>(outerCounter));
    }

    private List<Instruction<Register>> body() {
        var inner = new RegisterOperand<>(innerCounter);

        return List.of(
                new CopyInstruction(multiplicand, inner),
                new IncrementInstruction(new RegisterOperand<>(product)),
                new DecrementInstruction(inner),
                new JumpNotZeroInstruction(inner, INNER_OFFSET),
                new DecrementInstruction(new RegisterOperand<>(outerCounter)));
    }
}
