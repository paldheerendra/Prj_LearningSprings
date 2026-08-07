package com.sb.ds.LearningSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Aliens {

    @Autowired //field injection, we are injecting the dependency of Laptop class into Aliens class
    @Qualifier("desktop") //this is used to tell spring which bean to use when there are multiple beans of the same type
    Computer computer;

    //constructor injection, we are injecting the dependency of Laptop class into Aliens class
   /* public Aliens(Laptop laptop) {
        this.laptop = laptop;
        System.out.println("Aliens Constructor ...... ");
    }*/


   /* @Autowired //setter injection, we are injecting the dependency of Laptop class into Aliens class
    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
        System.out.println("Aliens Setter ...... ");
    }*/


    public void build() {
        computer.compile();
        System.out.println("Aliens Building ...... ");
    }


}
