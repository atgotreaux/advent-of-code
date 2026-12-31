package com.gotreaux.aoc.utils.vm.assembunny.instruction;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.vm.VirtualMachine;
import com.gotreaux.aoc.utils.vm.assembunny.Register;
import com.gotreaux.aoc.utils.vm.registers.Registers;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class MultiplicationLoopTest {

    @ParameterizedTest
    @MethodSource({"provideCompleted", "provideInterpreted", "provideEnteredAtClosingJump"})
    void registersAndInstructionPointer(
            Collection<String> lines,
            long[] initial,
            int steps,
            int expectedPointer,
            long[] expected) {
        var machine = machineOf(lines, initial);

        for (var step = 0; step < steps; step++) {
            machine.step();
        }

        assertEquals(expectedPointer, machine.getInstructionPointer());
        assertArrayEquals(expected, machine.getRegisterValues().toArray());
    }

    private static VirtualMachine<Register> machineOf(Collection<String> lines, long[] initial) {
        var instructions = lines.stream().map(InstructionFactory::of).toList();
        var registers =
                Registers.ofEnum(
                        Register.class,
                        Map.of(
                                Register.A, initial[0],
                                Register.B, initial[1],
                                Register.C, initial[2],
                                Register.D, initial[3]));

        return new VirtualMachine<>(instructions, registers);
    }

    private static List<String> loop(String multiplicand, String product, String outerCounter) {
        return List.of(
                "cpy %s %s".formatted(multiplicand, "c"),
                "inc %s".formatted(product),
                "dec %s".formatted("c"),
                "jnz %s -2".formatted("c"),
                "dec %s".formatted(outerCounter),
                "jnz %s -5".formatted(outerCounter));
    }

    private static List<String> prepend(String line, Collection<String> lines) {
        return Stream.concat(Stream.of(line), lines.stream()).toList();
    }

    private static long[] registers(long a, long b, long c, long d) {
        return new long[] {a, b, c, d};
    }

    private static Stream<Arguments> provideCompleted() {
        var toggledIntoLoop =
                List.of("tgl 2", "cpy b c", "dec a", "dec c", "jnz c -2", "dec d", "jnz d -5");

        return Stream.of(
                Arguments.of(
                        loop("b", "a", "d"),
                        registers(0L, 2L, 0L, 4L),
                        9,
                        6,
                        registers(8L, 2L, 0L, 0L)),
                Arguments.of(
                        loop("2", "a", "d"),
                        registers(0L, 7L, 0L, 4L),
                        9,
                        6,
                        registers(8L, 7L, 0L, 0L)),
                Arguments.of(
                        loop("b", "a", "d"),
                        registers(5L, 2L, 0L, 4L),
                        9,
                        6,
                        registers(13L, 2L, 0L, 0L)),
                Arguments.of(
                        toggledIntoLoop,
                        registers(0L, 2L, 0L, 4L),
                        10,
                        7,
                        registers(8L, 2L, 0L, 0L)));
    }

    private static Stream<Arguments> provideInterpreted() {
        return Stream.of(
                Arguments.of(
                        prepend("tgl 2", loop("b", "a", "d")),
                        registers(0L, 2L, 0L, 4L),
                        10,
                        1,
                        registers(-2L, 2L, 0L, 3L)),
                Arguments.of(
                        loop("a", "a", "d"),
                        registers(1L, 0L, 0L, 3L),
                        30,
                        6,
                        registers(8L, 0L, 0L, 0L)),
                Arguments.of(
                        loop("d", "a", "d"),
                        registers(0L, 0L, 0L, 3L),
                        27,
                        6,
                        registers(6L, 0L, 0L, 0L)));
    }

    private static Stream<Arguments> provideEnteredAtClosingJump() {
        return Stream.of(
                enteredAtClosingJump(loop("b", "c", "d"), registers(1L, 2L, 3L, 4L), 1),
                enteredAtClosingJump(loop("b", "d", "d"), registers(1L, 2L, 3L, 4L), 1),
                enteredAtClosingJump(loop("b", "a", "c"), registers(1L, 2L, 3L, 4L), 1),
                enteredAtClosingJump(loop("c", "a", "d"), registers(1L, 2L, 3L, 4L), 1),
                enteredAtClosingJump(loop("b", "a", "d"), registers(1L, 0L, 5L, 4L), 1),
                enteredAtClosingJump(loop("b", "a", "d"), registers(1L, -1L, 5L, 4L), 1),
                enteredAtClosingJump(loop("b", "a", "d"), registers(1L, 2L, 5L, -1L), 1),
                enteredAtClosingJump(loop("b", "a", "d"), registers(1L, 2L, 5L, 0L), 7),
                enteredAtClosingJump(
                        List.of("cpy b c", "inc a", "dec c", "jnz c -2", "inc d", "jnz d -5"),
                        registers(1L, 2L, 3L, 4L),
                        1),
                enteredAtClosingJump(
                        List.of("cpy b c", "inc a", "dec c", "jnz c -2", "dec d", "jnz d -6"),
                        registers(1L, 2L, 3L, 4L),
                        0),
                Arguments.of(
                        prepend("jnz 1 6", loop("b", "a", "d")),
                        registers(1L, 2L, 5L, 4L),
                        2,
                        7,
                        registers(9L, 2L, 0L, 0L)));
    }

    private static Arguments enteredAtClosingJump(
            Collection<String> loop, long[] registers, int expectedPointer) {
        return Arguments.of(prepend("jnz 1 6", loop), registers, 2, expectedPointer, registers);
    }
}
