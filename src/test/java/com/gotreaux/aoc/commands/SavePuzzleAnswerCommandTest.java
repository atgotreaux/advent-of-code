package com.gotreaux.aoc.commands;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.gotreaux.aoc.input.writer.DatabaseInputWriter;
import com.gotreaux.aoc.input.writer.InputWriter;
import com.gotreaux.aoc.persistence.entity.PuzzleEntityId;
import com.gotreaux.aoc.persistence.repository.PuzzleRepository;
import com.gotreaux.aoc.puzzles.year2015.day1.ApartmentFloorPuzzle;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import com.gotreaux.aoc.service.PuzzleService;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.shell.core.command.CommandExecutionException;
import org.springframework.shell.test.ShellAssertions;
import org.springframework.shell.test.ShellTestClient;
import org.springframework.shell.test.autoconfigure.ShellTest;
import org.springframework.test.annotation.DirtiesContext;

@ShellTest
@SpringBootTest
class SavePuzzleAnswerCommandTest {
    @Autowired private PuzzleRegistry puzzleRegistry;
    @Autowired private PuzzleService puzzleService;
    @Autowired private PuzzleRepository puzzleRepository;

    @Test
    void commandAvailable(@Autowired ShellTestClient client) throws Exception {
        var screen = client.sendCommand("help");

        await().atMost(2, TimeUnit.SECONDS)
                .untilAsserted(() ->
                        ShellAssertions.assertThat(screen)
                                .containsText(SavePuzzleAnswerCommand.COMMAND_NAME));
    }

    @Test
    void help(@Autowired ShellTestClient client) throws Exception {
        var screen = client.sendCommand(SavePuzzleAnswerCommand.COMMAND_NAME + " --help");

        await().atMost(2, TimeUnit.SECONDS)
                .untilAsserted(() ->
                        ShellAssertions.assertThat(screen)
                                .containsText(SavePuzzleAnswerCommand.COMMAND_NAME));
    }

    @Test
    void yearRequired(@Autowired ShellTestClient client) {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var exception =
                assertThrows(
                        CommandExecutionException.class,
                        () ->
                                client.sendCommand(
                                        SavePuzzleAnswerCommand.COMMAND_NAME
                                                + " -d "
                                                + puzzle.getDay()));

        assertTrue(
                exception.getCause().getMessage().contains("Required option '--year' is missing."));
    }

    @Test
    void dayRequired(@Autowired ShellTestClient client) {
        var puzzle = puzzleRegistry.getRandomPuzzle();

        var exception =
                assertThrows(
                        CommandExecutionException.class,
                        () ->
                                client.sendCommand(
                                        SavePuzzleAnswerCommand.COMMAND_NAME
                                                + " -y "
                                                + puzzle.getYear()));

        assertTrue(
                exception.getCause().getMessage().contains("Required option '--day' is missing."));
    }

    @Test
    @DirtiesContext
    void savesAnswers(@Autowired ShellTestClient client) throws Exception {
        var puzzle = new ApartmentFloorPuzzle();

        InputWriter inputWriter = new DatabaseInputWriter(puzzleService, puzzle);
        inputWriter.write(")())())");

        var screen =
                client.sendCommand(
                        SavePuzzleAnswerCommand.COMMAND_NAME
                                + " -y "
                                + puzzle.getYear()
                                + " -d "
                                + puzzle.getDay());

        await().atMost(2, TimeUnit.SECONDS)
                .untilAsserted(() -> ShellAssertions.assertThat(screen).containsText("-3"));

        var puzzleEntity =
                puzzleRepository
                        .findById(new PuzzleEntityId(puzzle.getYear(), puzzle.getDay()))
                        .orElseThrow();

        assertEquals("-3", puzzleEntity.getPartOneAnswer());
        assertEquals("1", puzzleEntity.getPartTwoAnswer());
    }

    @Test
    void failsIfNoInput(@Autowired ShellTestClient client) throws Exception {
        var puzzle = new ApartmentFloorPuzzle();

        var screen =
                client.sendCommand(
                        SavePuzzleAnswerCommand.COMMAND_NAME
                                + " -y "
                                + puzzle.getYear()
                                + " -d "
                                + puzzle.getDay());

        await().atMost(2, TimeUnit.SECONDS)
                .untilAsserted(() ->
                        ShellAssertions.assertThat(screen).containsText("Failed to save answers"));
    }
}
