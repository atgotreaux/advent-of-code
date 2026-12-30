package com.gotreaux.aoc.puzzles.year2016.day21;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.puzzles.year2016.day21.operation.OperationFactory;
import org.junit.jupiter.api.Test;

class ScramblerTest {

    @Test
    void scramble() {
        InputReader inputReader = new ResourceInputReader<>(ScrambledLettersAndHashPuzzle.class);

        var operations = inputReader.getInputStream().map(OperationFactory::of).toList();

        var scrambler = new Scrambler(operations);

        assertEquals("decab", scrambler.scramble("abcde"));
    }
}
