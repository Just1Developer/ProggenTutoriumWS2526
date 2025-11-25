package edu.kit.kastel.tutorium4;

public class Arrays {
    public static void main(String[] args) {
        Entry[] numbers = new Entry[10];

        Entry firstNumber = numbers[0];
        numbers[0] = new Entry(123);

        Entry firstNumberAgain = numbers[0];
        Entry firstNumberAgainAgain = numbers[0];
        firstNumberAgainAgain.setValue(456);

        System.out.println();
    }

    private static class Entry {
        private int value;
        public Entry(int value) {
            setValue(value);
        }

        public int getValue() {
            return value;
        }
        public void setValue(int value) {
            this.value = value;
        }
    }
}
