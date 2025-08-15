package com.headfirstjava.chapter09;

class SonOfBoo extends Boo {

    public SonOfBoo() {
        super("boo");
    }

    public SonOfBoo(int i) {
        super("Fred");
    }

    public SonOfBoo(String s) {
        super(42);
    }

    /* cannot resolve symbol
     * symbol:constructor Boo()
    public SonOfBoo(int i, String s) {
    }
    */

    /* cannot resolve symbol
     * symbol : constructor Boo(java.lang.String,java.lang.String)
    public SonOfBoo(String a, String b, String c) {
        super(a,b);
    }
    */

    public SonOfBoo(int i, int j) {
        super("man", j);
    }

    /* cannot resolve symbol
     * symbol : constructor Boo(int,java.lang.String)
    public SonOfBoo(int i, int x, int y) {
        super(i, "star");
    }
    */
}
