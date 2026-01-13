package edu.kit.kastel.tutorium7.commandpattern;

import edu.kit.kastel.tutorium7.GameInstance;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CommandHandler {

    private static final String COMMAND_NAME_QUIT = "quit";
    private static final String COMMAND_NAME_BOOK = "book";
    private static final String COMMAND_NAME_CHECK = "check";

    private static final String COMMAND_ARGUMENT_DELIMITER = " ";

    private final GameInstance gameInstance;
    private final Map<String, Command> commands = new HashMap<>();

    public CommandHandler(GameInstance gameInstance) {
        this.gameInstance = gameInstance;
        this.initialize();
    }

    public void startProcessing() {
        Scanner scanner = new Scanner(System.in);

        String line;
        while ((line = scanner.nextLine()) != null) {
            String[] splitCommand = line.split(COMMAND_ARGUMENT_DELIMITER);
            Command command = commands.get(splitCommand[0]);

            if (command == null) {
                System.out.println("Unknown command.");
                continue;
            }

            String[] commandArgs = Arrays.copyOfRange(splitCommand, 1, splitCommand.length);
            command.execute(gameInstance, commandArgs);
        }
    }

    private void initialize() {
        commands.put(COMMAND_NAME_QUIT, new CommandQuit());
        commands.put(COMMAND_NAME_BOOK, new CommandBook());
        commands.put(COMMAND_NAME_CHECK, new CommandCheck());
    }

}
