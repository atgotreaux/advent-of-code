package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class LogisticsSoftwareTest {

    @Test
    void preimage() {
        InputReader inputReader = new ResourceInputReader<>(SprawlingWarehousePuzzle.class);
        var software =
                new LogisticsSoftware(inputReader.getInputStream().map(Instruction::of).toList());

        var expected =
                new RangeSet(
                        List.of(
                                Range.of(412L),
                                new Range(415L, 416L),
                                new Range(421L, 424L),
                                new Range(429L, 430L),
                                Range.of(433L),
                                Range.of(438L),
                                new Range(441L, 442L),
                                new Range(447L, 450L),
                                new Range(455L, 456L),
                                new Range(459L, 460L),
                                new Range(463L, 464L),
                                new Range(469L, 472L),
                                new Range(477L, 478L),
                                Range.of(481L),
                                Range.of(486L),
                                new Range(489L, 490L),
                                new Range(495L, 498L),
                                new Range(503L, 504L),
                                Range.of(507L)));

        assertEquals(expected, software.preimage(2026L));
    }
}
