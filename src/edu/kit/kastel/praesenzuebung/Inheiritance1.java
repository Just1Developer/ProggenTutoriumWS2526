package edu.kit.kastel.praesenzuebung;

@SuppressWarnings("all")
public class Inheiritance1 {

    static class Parent {
        int x = 17;
        void f() { System.out.println("Parent"); h(); }
        void h() { System.out.println(x); }
    }

    static class Child extends Parent {
        int x = 42;
        void f() { System.out.println("Child"); h(); }
        void h() { System.out.println(x); }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.h();
    }

}
