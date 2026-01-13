package edu.kit.kastel.tutorium8;

public class Inheritance {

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
        public void b() { }
        void c() { }
    }

}
