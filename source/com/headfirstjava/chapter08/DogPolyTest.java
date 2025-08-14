package com.headfirstjava.chapter08;

public class DogPolyTest {
    public static void main(String[] args) {
        DogPolyTest test = new DogPolyTest();
        test.go();
    }

    public void go() {
        Dog aDog = new Dog();
        // Dog sameDog = getObject(aDog); // This line won't work! Even though the method returned a reference to the very same Dog the argument referred to, the return type Object means the compiler won't let you assign the returned reference to anything but Object.
        Object sameDog = getObject(aDog); // This works (although it may not be very useful, as you'll see in a moment) because you can assign ANYTHING to a reference of type Object, since every class passes the IS -A test for Object. Every object in Java is an instance of type Object, because every class in Java has Object at the top of its inheritance tree.
    }

    public Object getObject(Object o) {
        return o;
    }
}
