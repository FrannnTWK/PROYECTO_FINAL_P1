package com.PROYECTO_P1_JAVA.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TiendaController {

    @GetMapping("/")
    public String inicio() {
        return "tienda/inicio";
    }

    
    @GetMapping({"/tienda", "/catalogo"})
    public String catalogo() {
        return "tienda/catalogo";
    }

    
    @GetMapping("/carrito")
    public String carrito() {
        return "tienda/carrito";
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/registro")
    public String registro() {
        return "auth/registro";
    }
}

