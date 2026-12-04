package com.gotreaux.aoc.commands;

import com.gotreaux.aoc.input.reader.InputReaderFactory;
import com.gotreaux.aoc.registry.PuzzleRegistry;
import com.gotreaux.aoc.service.PuzzleService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.stereotype.Component;

@Component
class SavePuzzleAnswerCommand {

    static final String COMMAND_NAME = "save-puzzle-answer";
    private static final Logger logger = LoggerFactory.getLogger(SavePuzzleAnswerCommand.class);

    private final MessageSource messageSource;
    private final PuzzleRegistry puzzleRegistry;
    private final PuzzleService puzzleService;
    private final InputReaderFactory inputReaderFactory;

    SavePuzzleAnswerCommand(
            MessageSource messageSource,
            PuzzleRegistry puzzleRegistry,
            PuzzleService puzzleService,
            InputReaderFactory inputReaderFactory) {
        this.messageSource = messageSource;
        this.puzzleRegistry = puzzleRegistry;
        this.puzzleService = puzzleService;
        this.inputReaderFactory = inputReaderFactory;
    }

    @Command(
            name = COMMAND_NAME,
            description =
                    "Solve puzzle from database input and save the answers for regression testing",
            help =
                    """
                    Usage: save-puzzle-answer [OPTIONS]

                    Solve puzzle from database input and save the answers for regression testing

                    Options:
                      -y, --year    INTEGER    Save answer for advent calendar year between 2015-2026 (required)
                      -d, --day     INTEGER    Save answer for advent calendar day between 1-25 (required)
                    """,
            group = "Puzzle Commands")
    public String save(
            @Option(
                            longName = "year",
                            shortName = 'y',
                            required = true,
                            description = "Save answer for advent calendar year between 2015-2026")
                    @Min(2015)
                    @Max(2026)
                    Integer year,
            @Option(
                            longName = "day",
                            shortName = 'd',
                            required = true,
                            description = "Save answer for advent calendar day between 1-25")
                    @Min(1)
                    @Max(25)
                    Integer day) {
        logger.debug("Saving answer for puzzle of year '{}' and day '{}'", year, day);

        var puzzle = puzzleRegistry.getPuzzle(year, day);

        logger.debug("Found puzzle class '{}'", puzzle.getClass().getSimpleName());

        var locale = Locale.getDefault();
        try {
            var inputReader = inputReaderFactory.create(puzzle, InputReaderFactory.DATABASE_READER);
            var output = puzzle.solve(inputReader);

            puzzleService.saveAnswers(puzzle, output);

            var code = "puzzle.title.%d.%d".formatted(puzzle.getYear(), puzzle.getDay());
            var puzzleTitle = messageSource.getMessage(code, null, locale);

            return messageSource.getMessage(
                    "puzzle.command.save.saved",
                    new Object[] {
                        puzzleTitle,
                        String.valueOf(output.partOne()),
                        String.valueOf(output.partTwo())
                    },
                    locale);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);

            return messageSource.getMessage(
                    "puzzle.command.save.failed-to-save",
                    new Object[] {String.valueOf(year), String.valueOf(day)},
                    locale);
        }
    }
}
