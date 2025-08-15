package com.headfirstjava.chapter09;

import java.awt.Color;
class Mini extends Car {

    Color color;

    public Mini() {
        this(Color.RED);
    }

    public Mini(Color c) {
        super("Mini");
        color = c;
        // more initialization
    }

    public Mini(int size) {
        this(Color.RED);
        // super(size); // Won't work!! Can't have super() and this() in the same constructor, because they each must be the first statement!
    }
}
