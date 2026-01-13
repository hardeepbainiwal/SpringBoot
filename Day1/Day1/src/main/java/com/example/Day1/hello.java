package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
    @GetMapping("/home")
    public String home(){
        return "This is the home page.";
    }
    @GetMapping("/about")
    public String about(){
        return "This is the about page.";
    }
    @GetMapping("/features")
    public String features(){
        return "This is the features page.";
    }
}

