package edu.kit.kastel.praesenzuebung;

@SuppressWarnings("all")
public class Inheiritance7 {

    public interface A {
        void a();
        void b();
    }

    public abstract class B {
        abstract void c();
        public void a() {

        }
    }

    public class C extends B implements A {
        public void a() { }
        public void b() { }
        public void c() { }
    }

}
