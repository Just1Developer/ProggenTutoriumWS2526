package edu.kit.kastel.tutorium10;

public class AutoCloseableTest {

    public static void main(String[] args) {
        try (Closeable closeable = new Closeable()) {

        }
    }

}
