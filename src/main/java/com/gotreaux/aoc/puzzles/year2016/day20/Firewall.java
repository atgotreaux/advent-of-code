package com.gotreaux.aoc.puzzles.year2016.day20;

import com.gotreaux.aoc.utils.range.Range;
import com.gotreaux.aoc.utils.range.RangeSet;

record Firewall(RangeSet allowed) {

    static Firewall of(RangeSet blocked, Range addresses) {
        return new Firewall(blocked.complement(addresses));
    }

    long lowestAllowedAddress() {
        return allowed.min();
    }

    long numberOfAllowedAddresses() {
        return allowed.size();
    }
}
