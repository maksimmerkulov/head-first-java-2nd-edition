package com.headfirstjava.chapter08;

public class MakeCanine {
    public void go() {
        Canine c;
        c = new Dog();
        // c = new Canine(); // class Canine is marked abstract, so the compiler will NOT let you do this.
        c.roam();
    }
}
