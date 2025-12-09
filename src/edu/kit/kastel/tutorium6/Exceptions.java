package edu.kit.kastel.tutorium6;

public class Exceptions {
    
    public void doSomething(String argument) {
        try {
            if (argument == null) {
                argumentWasNullHandling();
                Integer.parseInt("99999999999999999");
            }
        } catch (NumberFormatException exception) {
            argumentWasNullHandling();
        } catch (IllegalArgumentException exception) {
            System.out.println();
            argumentWasNullHandling();
        }
    }

    /**
     * @throws IllegalReferenceException when the argument is null.
     */
    public static void argumentWasNullHandling() {
        throw new IllegalReferenceException("Argument was null");
    }
    
}
