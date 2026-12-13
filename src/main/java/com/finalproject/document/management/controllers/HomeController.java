package com.finalproject.document.management.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"/", "/test"})
    public String getHomePage(){
        return "index";
    }
}
