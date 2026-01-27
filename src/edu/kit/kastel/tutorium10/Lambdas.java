package edu.kit.kastel.tutorium10;

public class Lambdas {

    @SuppressWarnings("all")
    public static void main(String[] args) {

        doSomethingWithRandomNumber((randomNumber) -> {
            System.out.println(randomNumber);
        });
        doSomethingWithRandomNumber((randomNumber) -> {
            System.out.println(randomNumber);
        });
        doSomethingWithRandomNumber((randomNumber) -> {
            System.out.println(randomNumber);
        });
        doSomethingWithRandomNumber((randomNumber) -> {
            System.out.println(randomNumber);
        });
        System.out.println("Weitere Logik");




        long time = System.currentTimeMillis();
        long delayMS = 2000;
        while (System.currentTimeMillis() < time + delayMS) ;

    }

    public interface RandomNumberRunnable {
        void run(int randomNumber);
    }

    public static void doSomethingWithRandomNumber(RandomNumberRunnable runnable) {
        Thread.startVirtualThread(() -> {
            int randomNumber = generateRandomNumber();
            runnable.run(randomNumber);
        });
    }

    public static int generateRandomNumber() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            // ignore
        }
        return (int) (Math.random() * 100000);
    }



}
