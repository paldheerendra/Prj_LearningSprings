package com.web.sb.SimpleWebApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//Rest controller is a convenience annotation that combines @Controller and @ResponseBody,
// which means that the methods in this class will return data directly instead of rendering a view.
@RestController
public class HomeController {

        @RequestMapping("/")
       // @ResponseBody //ResponseBody annotation is used to indicate that the return value of the method should be bound to the web response body. We can use with @Controller annotation to return data directly instead of rendering a view.
        public String greet() {
            return "Welcome to Spring-boot Application!!";
        }

        @RequestMapping("/about")
        public String about() {
            return "This is a simple web application built using Spring Boot.";
        }
}
