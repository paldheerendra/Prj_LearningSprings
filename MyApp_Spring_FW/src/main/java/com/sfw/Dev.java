package com.sfw;

public class Dev {

    private Computer computer;

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        this.computer = computer;
    }
    public void build() {
        System.out.println("Building Aliens with spring fw...");

        computer.compile();
    }


}
