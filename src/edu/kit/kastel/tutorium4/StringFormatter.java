package edu.kit.kastel.tutorium4;

public class Scanner {

    private static final String PLACEMENT_FORMAT = "Hallo %s (%s), deine Platzierung ist Platz %d.";

    public String formatPlacement(String name, String color, int placement) {
        // Hallo <name> (<Farbe>), deine Platzierung ist Platz <Platz>.
        //return "Hallo " + name + " (" + color + "), deine Platzierung ist Platz " + placement + ".";
        return PLACEMENT_FORMAT.formatted(name, color, placement);
    }
}
