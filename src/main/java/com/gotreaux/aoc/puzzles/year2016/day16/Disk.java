package com.gotreaux.aoc.puzzles.year2016.day16;

import java.util.function.IntPredicate;

record Disk(int length) {

    Disk {
        if (length < 1 || length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Disk length must be positive and even: %d".formatted(length));
        }
    }

    String checksum(IntPredicate data) {
        var chunkSize = Integer.lowestOneBit(length);
        var result = new StringBuilder(length / chunkSize);

        for (var start = 0; start < length; start += chunkSize) {
            var oddParity = false;
            for (var i = start; i < start + chunkSize; i++) {
                oddParity ^= data.test(i);
            }
            result.append(oddParity ? '0' : '1');
        }

        return result.toString();
    }
}
