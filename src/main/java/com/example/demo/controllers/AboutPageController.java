package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AboutPageController {

    @RequestMapping("/mainscreen")
    public String aboutPage() {
        return "mainscreen";
    }
}
