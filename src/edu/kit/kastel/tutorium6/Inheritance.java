package edu.kit.kastel.tutorium6;

public class Inheritance {

    @SuppressWarnings("all")
    public static void main(String[] args) {
        Piece piece = new Pawn();

        if (piece instanceof Pawn) {
            Pawn pawn = (Pawn) piece;
            System.out.println(pawn.getRepresentation());
        }
    }
}
