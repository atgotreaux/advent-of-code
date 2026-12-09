package com.gotreaux.aoc.puzzles.year2026.day7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.math.LinearEquation;
import com.gotreaux.aoc.utils.math.Rational;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class InstructionTest {

    @ParameterizedTest
    @MethodSource("provideOf")
    void of(CharSequence line, Instruction expected) {
        assertEquals(expected, Instruction.of(line));
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "",
                "unknown",
                "X is at",
                "X is near 123,456",
                "X is at 123",
                "X is at abc,def",
                "x is at 123,456",
                "Y is -2 from X",
                "Y is -2,+8 to X",
                "Z is between X",
                "Z is between X or Y",
                "Z is between X and Y extra"
            })
    void throwsIfInvalidInstruction(CharSequence line) {
        assertThrows(IllegalArgumentException.class, () -> Instruction.of(line));
    }

    @Test
    void mergesRepeatedLabels() {
        var selfRelative = Instruction.relative("G", "G", Point.ORIGIN);
        var sameEndpoints = Instruction.between("Z", "X", "X");

        assertEquals(Map.of("G", Rational.ZERO), selfRelative.coefficients());
        assertEquals(
                Map.of("Z", Rational.of(2), "X", Rational.of(-2)), sameEndpoints.coefficients());
    }

    @Test
    void toEquationProjectsAxis() {
        var instruction = Instruction.relative("Y", "X", new Point(-2, 8));

        assertEquals(
                new LinearEquation<>(
                        Map.of("Y", Rational.ONE, "X", Rational.of(-1)), Rational.of(-2)),
                instruction.toEquation(Point::x));
        assertEquals(
                new LinearEquation<>(
                        Map.of("Y", Rational.ONE, "X", Rational.of(-1)), Rational.of(8)),
                instruction.toEquation(Point::y));
    }

    private static Stream<Arguments> provideOf() {
        return Stream.of(
                Arguments.of("X is at 123,456", Instruction.known("X", new Point(123, 456))),
                Arguments.of("Y is -2,+8 from X", Instruction.relative("Y", "X", new Point(-2, 8))),
                Arguments.of("Z is between X and Y", Instruction.between("Z", "X", "Y")),
                Arguments.of(
                        "A is at 10606,13707", Instruction.known("A", new Point(10606, 13707))),
                Arguments.of(
                        "B is +17,-161 from A",
                        Instruction.relative("B", "A", new Point(17, -161))),
                Arguments.of(
                        "C is -91,+60 from D", Instruction.relative("C", "D", new Point(-91, 60))),
                Arguments.of("G is +0,-0 from H", Instruction.relative("G", "H", Point.ORIGIN)),
                Arguments.of("SHOVEL is between F and C", Instruction.between("SHOVEL", "F", "C")));
    }
}
