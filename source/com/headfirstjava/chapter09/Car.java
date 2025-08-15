package com.headfirstjava.chapter09;

public abstract class Car {
    private String name;
    private int size;

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public Car(String theName) {
        name = theName;
    }

    public Car(int theSize) {
        size = theSize;
    }
}
