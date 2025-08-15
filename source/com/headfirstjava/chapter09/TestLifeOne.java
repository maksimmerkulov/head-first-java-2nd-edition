package com.headfirstjava.chapter09;

public class TestLifeOne {

    public void read() {
        int s = 42; // 's' is scoped to the read() method, so it can't be used anywhere else
        sleep();
    }

    public void sleep() {
        // s = 7; // BAD!! Not legal to use 's' here!
    }
}
