package edu.kit.kastel.praesenzuebung;

@SuppressWarnings("all")
public class Inheiritance5 {

    static class Parent {
        static int x = 17;

        public Parent() {
            System.out.println("A");
            h();
        }

        void h() { System.out.println(x); }
    }

    static class Child extends Parent {
        static int x = 42;

        public Child() {
            System.out.println("B");
        }

        void h() { System.out.println(x); }
    }

    public static void main(String[] args) {
        Parent p = new Child();
    }

}
