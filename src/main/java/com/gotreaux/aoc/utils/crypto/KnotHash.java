package com.gotreaux.aoc.utils.crypto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public record KnotHash(List<Integer> lengths, int size) {

    private static final int HASH_SIZE = 256;
    private static final int HASH_ROUNDS = 64;
    private static final int BLOCK_SIZE = 16;
    private static final List<Integer> LENGTH_SUFFIX = List.of(17, 31, 73, 47, 23);

    public KnotHash {
        lengths = List.copyOf(lengths);
        for (var length : lengths) {
            if (length < 0 || length > size) {
                throw new IllegalArgumentException(
                        "Length must be between 0 and %d: %d".formatted(size, length));
            }
        }
    }

    @Override
    public List<Integer> lengths() {
        return List.copyOf(lengths);
    }

    public static String hash(CharSequence input) {
        var hash = ofAscii(input);

        return hash.tie(HASH_ROUNDS).stream()
                .gather(Gatherers.windowFixed(BLOCK_SIZE))
                .map(block -> block.stream().reduce(0, (x, y) -> x ^ y))
                .map("%02x"::formatted)
                .collect(Collectors.joining());
    }

    public static KnotHash ofInts(String input, int size) {
        var lengths = Arrays.stream(input.split(",")).map(Integer::parseInt).toList();

        return new KnotHash(lengths, size);
    }

    static KnotHash ofAscii(CharSequence input) {
        var lengths = Stream.concat(input.chars().boxed(), LENGTH_SUFFIX.stream()).toList();

        return new KnotHash(lengths, HASH_SIZE);
    }

    public List<Integer> tie(int rounds) {
        List<Integer> marks = new ArrayList<>(IntStream.range(0, size).boxed().toList());

        var position = 0;
        var skipSize = 0;
        for (var round = 0; round < rounds; round++) {
            for (var length : lengths) {
                var step = length + skipSize;
                Collections.reverse(marks.subList(0, length));
                Collections.rotate(marks, -step);
                position += step;
                skipSize++;
            }
        }
        Collections.rotate(marks, position);

        return List.copyOf(marks);
    }
}
