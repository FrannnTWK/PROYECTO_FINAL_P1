package com.PROYECTO_P1_JAVA.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CarritoController {

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }
}

