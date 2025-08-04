package com.example.demo.member.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MemberController {
    @GetMapping({"/", "/home"})
    public String home() {
        return "home";  // src/main/resources/templates/home.html
    }
}
