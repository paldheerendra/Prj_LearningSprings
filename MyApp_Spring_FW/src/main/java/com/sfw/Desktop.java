package com.sfw;

public class Desktop implements Computer {

    public Desktop() {
        System.out.println("Desktop constructor called...");
    }

    @Override
    public void compile() {
        System.out.println("Compiling code with Desktop...");
    }
}
