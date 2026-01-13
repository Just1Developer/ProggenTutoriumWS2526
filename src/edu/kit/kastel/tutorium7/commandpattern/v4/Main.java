package edu.kit.kastel.tutorium7.commandpattern.v4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final String COMMAND_NAME_QUIT = "quit";
    private static final String COMMAND_NAME_BOOK = "book";
    private static final String COMMAND_NAME_CHECK = "check";

    private static final Map<String, Command> commands = new HashMap<>();

    private static final String COMMAND_ARGUMENT_DELIMITER = " ";

    public static void main(String[] args) {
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
            command.execute(commandArgs);
        }
    }

    private static void initialize() {
        commands.put(COMMAND_NAME_QUIT, new CommandQuit());
        commands.put(COMMAND_NAME_BOOK, new CommandBook());
        commands.put(COMMAND_NAME_CHECK, new CommandCheck());
    }

}
