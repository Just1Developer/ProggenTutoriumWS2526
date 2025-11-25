package edu.kit.kastel.tutorium4.demo;

import edu.kit.kastel.tutorium4.StringFormatter;

public class Visibility {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        scanner.nextLine();

        StringFormatter formatStrings = new StringFormatter();
        formatStrings.formatPlacement("Thomas", "Lila", 2);
    }
}
