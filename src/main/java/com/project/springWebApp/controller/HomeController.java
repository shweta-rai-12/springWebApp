package com.project.springWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String home() {
        return "Welcome to my spring web aplication";
    }

    @RequestMapping("about")
    public String about(){
        return "About page of the application";
    }
}
