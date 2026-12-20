package com.gotreaux.aoc.puzzles.year2015.day25;

import java.math.BigInteger;

record Machine(BigInteger firstCode, BigInteger multiplier, BigInteger modulus) {

    long messageAt(CodePosition position) {
        var factor = multiplier.modPow(position.stepsFromStart(), modulus);

        return firstCode.multiply(factor).mod(modulus).longValueExact();
    }
}
