package edu.kit.kastel.tutorium7.commandpattern;

import edu.kit.kastel.tutorium7.GameInstance;

public interface Command {
    void execute(GameInstance gameInstance, String[] args);
}
