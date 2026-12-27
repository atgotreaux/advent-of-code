package com.gotreaux.aoc.utils.crypto;

import java.nio.charset.StandardCharsets;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public final class Hasher {

    private static final String MD5 = "MD5";
    private static final HexFormat HEX_FORMAT = HexFormat.of();
    private static final byte[] HEX_BYTES = "0123456789abcdef".getBytes(StandardCharsets.US_ASCII);

    public static Hasher md5() {
        return new Hasher(MD5);
    }

    private final String algorithm;

    public Hasher(String algorithm) {
        createDigest(algorithm);
        this.algorithm = algorithm;
    }

    public String hash(String input) {
        var digest = createDigest(algorithm);

        var bytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

        return HEX_FORMAT.formatHex(bytes);
    }

    public String hash(String input, int rounds) {
        if (rounds < 1) {
            throw new IllegalArgumentException("Rounds must be positive: %d".formatted(rounds));
        }

        var digest = createDigest(algorithm);
        var bytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        var hex = new byte[bytes.length << 1];

        try {
            for (var round = 1; round < rounds; round++) {
                encodeHex(bytes, hex);
                digest.update(hex);
                digest.digest(bytes, 0, bytes.length);
            }
        } catch (DigestException e) {
            throw new IllegalStateException("Failed to compute digest", e);
        }

        return HEX_FORMAT.formatHex(bytes);
    }

    private static MessageDigest createDigest(String algorithm) {
        try {
            return MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("%s algorithm not found".formatted(algorithm), e);
        }
    }

    private static void encodeHex(byte[] bytes, byte[] hex) {
        for (var i = 0; i < bytes.length; i++) {
            var unsigned = Byte.toUnsignedInt(bytes[i]);
            hex[i << 1] = HEX_BYTES[unsigned >>> 4];
            hex[(i << 1) + 1] = HEX_BYTES[unsigned & 0x0F];
        }
    }
}
