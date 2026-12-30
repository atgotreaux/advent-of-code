package com.gotreaux.aoc.puzzles.year2016.day20;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class FirewallTest {

    private static final Range ADDRESSES = new Range(0L, 9L);
    private static final RangeSet BLOCKED =
            new RangeSet(List.of(new Range(5L, 8L), new Range(0L, 2L), new Range(4L, 7L)));

    @Test
    void lowestAllowedAddress() {
        var firewall = Firewall.of(BLOCKED, ADDRESSES);

        assertEquals(3L, firewall.lowestAllowedAddress());
    }

    @Test
    void numberOfAllowedAddresses() {
        var firewall = Firewall.of(BLOCKED, ADDRESSES);

        assertEquals(2L, firewall.numberOfAllowedAddresses());
    }
}
