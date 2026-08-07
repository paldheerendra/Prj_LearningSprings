package com.sb.ds.LearningSpring;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {

    public void compile() {
        System.out.println("Compiling code on desktop...... ");
    }
}
