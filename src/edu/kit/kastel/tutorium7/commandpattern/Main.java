package edu.kit.kastel.tutorium7.commandpattern;

import edu.kit.kastel.tutorium7.GameInstance;

public class Main {

    public static void main(String[] args) {
        GameInstance gameInstance = new GameInstance();
        CommandHandler commandHandler = new CommandHandler(gameInstance);
        commandHandler.startProcessing();
    }
}
