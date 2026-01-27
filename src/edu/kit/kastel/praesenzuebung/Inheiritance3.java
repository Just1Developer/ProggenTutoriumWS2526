package edu.kit.kastel.praesenzuebung;

@SuppressWarnings("all")
public class Inheiritance3 {

    static class Parent {
        static int x = 17;
        static void f() { System.out.println("Parent"); h(); }
        static void h() { System.out.println(x); }
    }

    static class Child extends Parent {
        static int x = 42;
        static void f() { System.out.println("Child"); h(); }
        static void h() { System.out.println(x); }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.f();
    }

}
