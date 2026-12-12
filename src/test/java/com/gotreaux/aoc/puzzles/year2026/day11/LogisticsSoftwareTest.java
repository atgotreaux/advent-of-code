package com.gotreaux.aoc.puzzles.year2026.day11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.input.reader.InputReader;
import com.gotreaux.aoc.input.reader.ResourceInputReader;
import java.util.List;
import org.junit.jupiter.api.Test;

class LogisticsSoftwareTest {

    @Test
    void preimage() {
        InputReader inputReader = new ResourceInputReader<>(SprawlingWarehousePuzzle.class);
        var software =
                new LogisticsSoftware(inputReader.getInputStream().map(Instruction::of).toList());

        var expected =
                new IntervalSet(
                        List.of(
                                Interval.of(412L),
                                new Interval(415L, 416L),
                                new Interval(421L, 424L),
                                new Interval(429L, 430L),
                                Interval.of(433L),
                                Interval.of(438L),
                                new Interval(441L, 442L),
                                new Interval(447L, 450L),
                                new Interval(455L, 456L),
                                new Interval(459L, 460L),
                                new Interval(463L, 464L),
                                new Interval(469L, 472L),
                                new Interval(477L, 478L),
                                Interval.of(481L),
                                Interval.of(486L),
                                new Interval(489L, 490L),
                                new Interval(495L, 498L),
                                new Interval(503L, 504L),
                                Interval.of(507L)));

        assertEquals(expected, software.preimage(2026L));
    }
}
