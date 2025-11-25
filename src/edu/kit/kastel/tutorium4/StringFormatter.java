package edu.kit.kastel.tutorium4;

public class StringFormatter {

    private static final String PLACEMENT_FORMAT = "Hallo %s (%s), deine Platzierung ist Platz %d.";

    /**
     * Takes a name, color and placement and returns a formatted string that
     * greets the player and tells them their placement.<br/>
     * The placement should be 1-indexed.
     *
     * <p>
     *     Name should not be null, otherwise this method throws an illegal argument exception.
     * </p>
     *
     * @param name the name of the player. Not null.
     * @param color the color of the player.
     * @param placement the place achieved by the player this round.
     * @return A formatted string to greet the player using the provided parameters.
     * @throws IllegalArgumentException if the name is null.
     */
    public String formatPlacement(String name, String color, int placement) {
        // Hallo <name> (<Farbe>), deine Platzierung ist Platz <Platz>.
        //return "Hallo " + name + " (" + color + "), deine Platzierung ist Platz " + placement + ".";

        if (name == null) {
            throw new IllegalArgumentException();
        }

        return PLACEMENT_FORMAT.formatted(name, color, placement);
    }
}
