package com.gotreaux.aoc.puzzles.year2017.day8;

import com.gotreaux.aoc.utils.enums.LabeledEnum;
import com.gotreaux.aoc.utils.vm.registers.Registers;

enum Operation implements LabeledEnum<String> {
    INCREASE("inc"),
    DECREASE("dec");

    private final String label;

    Operation(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    void apply(Registers<String> registers, String target, long amount) {
        switch (this) {
            case INCREASE -> registers.add(target, amount);
            case DECREASE -> registers.add(target, Math.negateExact(amount));
        }
    }
}
