package com.gotreaux.aoc.utils.math;

import java.math.BigInteger;

public record Congruence(long remainder, long modulus) {

    public static final Congruence ANY = new Congruence(0L, 1L);

    public Congruence {
        if (modulus < 1L) {
            throw new IllegalArgumentException("Modulus must be positive: %d".formatted(modulus));
        }
        remainder = Math.floorMod(remainder, modulus);
    }

    public Congruence intersect(Congruence other) {
        var gcd = MathUtils.gcd(modulus, other.modulus());
        var delta = other.remainder() - remainder;
        if (delta % gcd != 0L) {
            throw new IllegalArgumentException(
                    "Inconsistent congruences: %s and %s".formatted(this, other));
        }

        var reducedBase = BigInteger.valueOf(modulus / gcd);
        var reducedModulus = BigInteger.valueOf(other.modulus() / gcd);
        var inverse = reducedBase.modInverse(reducedModulus);
        var stepCount =
                BigInteger.valueOf(delta / gcd)
                        .multiply(inverse)
                        .mod(reducedModulus)
                        .longValueExact();

        var combinedModulus = Math.multiplyExact(modulus / gcd, other.modulus());
        var combinedRemainder = Math.addExact(remainder, Math.multiplyExact(modulus, stepCount));

        return new Congruence(combinedRemainder, combinedModulus);
    }
}
