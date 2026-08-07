package com.sfw;

public class Laptop implements Computer{

    public Laptop() {
        System.out.println("Laptop constructor called...");
    }
    public void compile() {
        System.out.println("Compiling code with Laptop...");
    }
}
