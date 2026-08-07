package com.sb.ds.LearningSpring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary //primary annotation is used to tell spring that this is the primary bean to be used when there are multiple beans of the same type
public class Laptop implements Computer {

    public void compile() {
        System.out.println("Compiling code on laptop...... ");
    }
}
