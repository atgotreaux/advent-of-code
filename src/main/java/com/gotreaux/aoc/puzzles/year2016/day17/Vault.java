package com.gotreaux.aoc.puzzles.year2016.day17;

import com.gotreaux.aoc.utils.cartesian.Point;
import com.gotreaux.aoc.utils.crypto.Hasher;
import com.gotreaux.aoc.utils.graph.BFS;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

record Vault(String passcode) {

    private static final int SIZE = 4;
    private static final Point START = Point.ORIGIN;
    private static final Point TARGET = new Point(SIZE - 1, SIZE - 1);
    private static final Hasher HASHER = Hasher.md5();

    Vault {
        if (passcode.isBlank()) {
            throw new IllegalArgumentException("Passcode cannot be blank");
        }
    }

    Collection<String> pathsToVault() {
        var bfs = new BFS<>(this::neighbors);

        return bfs.getDistances(new Room(START, "")).keySet().stream()
                .filter(Vault::isTarget)
                .map(Room::path)
                .toList();
    }

    List<Room> neighbors(Room room) {
        if (isTarget(room)) {
            return List.of();
        }

        var hash = HASHER.hash(passcode + room.path());

        return Arrays.stream(Door.values())
                .filter(door -> door.isOpen(hash))
                .map(room::move)
                .filter(next -> isWithinBounds(next.position()))
                .toList();
    }

    private static boolean isTarget(Room room) {
        return room.position().equals(TARGET);
    }

    private static boolean isWithinBounds(Point position) {
        return position.x() >= 0 && position.x() < SIZE && position.y() >= 0 && position.y() < SIZE;
    }
}
