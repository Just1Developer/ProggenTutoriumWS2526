package edu.kit.kastel.tutorium6;

public class Piece implements Moverable {
    static int x = 3;

    public Piece(String position) {
        System.out.println("A " + position);
    }

    public void moveTo(String field) {
        throw new IllegalStateException();
    }

    public String getRepresentation() {
        return " ";
    }

    @Override
    public void move() {

    }
}
