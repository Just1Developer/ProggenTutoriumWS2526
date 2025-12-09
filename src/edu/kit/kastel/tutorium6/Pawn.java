package edu.kit.kastel.tutorium6;

public class Pawn extends Piece {
    static int x = 5;

    public Pawn() {
        super("pawn");
        System.out.println("B");
    }

    @Override
    public String getRepresentation() {
        return "P";
    }

    @Override
    public String toString() {
        return getRepresentation();
    }
}
