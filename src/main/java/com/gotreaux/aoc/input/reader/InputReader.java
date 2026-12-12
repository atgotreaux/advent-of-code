package com.gotreaux.aoc.input.reader;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public interface InputReader {
    String getInputString();

    Stream<String> getInputStream();

    List<String> getInputList();

    default List<List<String>> getInputGroups() {
        Collection<List<String>> groups = new ArrayList<>();
        Collection<String> group = new ArrayList<>();

        for (var line : getInputList()) {
            if (!line.isBlank()) {
                group.add(line);
            } else if (!group.isEmpty()) {
                groups.add(List.copyOf(group));
                group.clear();
            }
        }
        if (!group.isEmpty()) {
            groups.add(List.copyOf(group));
        }

        return List.copyOf(groups);
    }
}
