package edu.kit.kastel.praesenzuebung;

@SuppressWarnings("all")
public class Inheiritance4 {

    static class Parent {
        static int x = 17;
        void f() { System.out.println("Parent"); h(); }
        void h() { System.out.println(x); }
    }

    static class Child extends Parent {
        static int x = 42;
        void h() { System.out.println(x); }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.h();
    }

}
