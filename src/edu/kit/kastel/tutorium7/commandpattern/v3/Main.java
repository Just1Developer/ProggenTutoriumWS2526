package edu.kit.kastel.tutorium7.commandpattern.v3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    private static final String COMMAND_ARGUMENT_DELIMITER = " ";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String line;
        while ((line = scanner.nextLine()) != null) {
            String[] splitCommand = line.split(COMMAND_ARGUMENT_DELIMITER);
            Command command = Command.parse(splitCommand[0]);
            String[] commandArgs = Arrays.copyOfRange(splitCommand, 1, splitCommand.length);

            switch (command) {
                case QUIT:
                    return;
                case BOOK:
                    System.out.println("Booking something");
                    break;
                case CHECK:
                    System.out.println("Checking reservation");
                    break;
                default:
                    System.out.println("Unknown command.");
                    break;
            }
        }
    }
}
