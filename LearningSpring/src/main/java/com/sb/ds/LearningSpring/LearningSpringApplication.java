package com.sb.ds.LearningSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LearningSpringApplication {

	public static void main(String[] args) {

		//SpringApplication.run(LearningSpringApplication.class, args);
		ApplicationContext context = SpringApplication.run(LearningSpringApplication.class, args);

		//this is dependency injection, we are getting the bean from the context and using it
		Aliens aliens = context.getBean(Aliens.class);

		aliens.build();
	}

}
