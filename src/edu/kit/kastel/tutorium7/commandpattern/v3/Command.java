package edu.kit.kastel.tutorium7.commandpattern.v3;

public enum Command {
    QUIT("quit"),
    BOOK("book"),
    CHECK("check"),
    UNKNOWN("");

    private final String name;

    Command(String name) {
        this.name = name;
    }

    public static Command parse(String name) {
        for (Command cmd : Command.values()) {
            if (name.equals(cmd.name)) return cmd;
        }
        return UNKNOWN;
    }
}
