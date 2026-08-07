package com.sfw;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args ) {


        //applicationContext is an interface that provides the configuration for the application. It is used to get the beans defined in the spring.xml file.
        // Load the spring.xml file and get the Aliens bean
       // ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        ApplicationContext context = new ClassPathXmlApplicationContext("spring_autowire.xml");

        // Get the Aliens bean from the context and call the build method
        //Aliens aliens = context.getBean(Aliens.class);
        /*Aliens aliens = (Aliens) context.getBean("aliens");*/
        //aliens.build();

        /*System.out.println("Aliens age is: " + aliens.getAge());*/

        Dev dev = (Dev) context.getBean("dev");

        dev.build();

    }
}
