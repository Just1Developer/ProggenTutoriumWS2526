package edu.kit.kastel.tutorium8;

public class StaticBinding {

    static class A {
        static String getString() {
            return "A";
        }
        public void print() {
            System.out.println(getString());
        }
    }

    static class B extends A {
        static String getString() {
            return "B";
        }
        @Override
        public void print() {
            System.out.println(getString());
        }
    }

    public static void main(String[] args) {
        A a = new B();
        System.out.println(a.getString());
        a.print();
    }

}
