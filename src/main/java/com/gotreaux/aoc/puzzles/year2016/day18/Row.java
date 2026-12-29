package com.gotreaux.aoc.puzzles.year2016.day18;

import com.gotreaux.aoc.utils.enums.EnumUtils;
import java.math.BigInteger;
import java.util.stream.IntStream;

record Row(BigInteger traps, BigInteger mask) {

    static Row of(String line) {
        if (line.isEmpty()) {
            throw new IllegalArgumentException("Row must not be empty");
        }

        var traps =
                IntStream.range(0, line.length())
                        .filter(i -> EnumUtils.of(Tile.class, line.charAt(i)) == Tile.TRAP)
                        .boxed()
                        .reduce(BigInteger.ZERO, BigInteger::setBit, BigInteger::or);

        var mask = BigInteger.ONE.shiftLeft(line.length()).subtract(BigInteger.ONE);

        return new Row(traps, mask);
    }

    Row next() {
        return new Row(traps.shiftLeft(1).xor(traps.shiftRight(1)).and(mask), mask);
    }

    int safeTiles() {
        return mask.bitCount() - traps.bitCount();
    }
}
