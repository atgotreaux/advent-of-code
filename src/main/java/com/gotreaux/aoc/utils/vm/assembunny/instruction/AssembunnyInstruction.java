package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import com.gotreaux.aoc.utils.vm.Instruction;
import com.gotreaux.aoc.utils.vm.assembunny.Register;

interface AssembunnyInstruction extends Instruction<Register> {

    AssembunnyInstruction toggle();
}
