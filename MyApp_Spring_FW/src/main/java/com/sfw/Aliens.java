package com.sfw;

public class Aliens {

    private Laptop laptop;
    private int age;
    public Aliens() {
        System.out.println("Aliens constructor called...");
    }

    public Aliens(int age) {
        this.age = age;
        System.out.println("Aliens constructor called with age: " + age);
    }

    public Aliens(Laptop laptop) {
        this.laptop = laptop;
        System.out.println("Aliens constructor called with Laptop...");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    public void build() {
        System.out.println("Building Aliens with spring fw...");

        laptop.compile();
    }


}
