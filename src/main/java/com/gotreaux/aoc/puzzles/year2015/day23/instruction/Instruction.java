package com.gotreaux.aoc.puzzles.year2015.day23.instruction;

import java.util.Map;

public interface Instruction {

    int advance(int instructionIndex, Map<String, Integer> registers);

    Map<String, Integer> execute(Map<String, Integer> registers);
}
