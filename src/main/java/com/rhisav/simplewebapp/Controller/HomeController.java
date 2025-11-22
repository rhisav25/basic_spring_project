package com.rhisav.simplewebapp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "Hello Welcome to Rhisav's application!";
    }

    @RequestMapping("/about")
    public String about(){
        return "I am learning spring boot";
    }
}
