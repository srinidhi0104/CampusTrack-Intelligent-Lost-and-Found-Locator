package com.example.InfosysSpringBoardProject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // Redirect root URL to signup page
        return "redirect:/signup.html";
    }
}
