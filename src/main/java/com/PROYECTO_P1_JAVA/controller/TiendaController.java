package com.PROYECTO_P1_JAVA.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TiendaController {

    @GetMapping("/")
    public String inicio() {
        return "tienda/inicio";
    }

    // El menú "Tienda" de inicio.html y catalogo.html apunta a /tienda -> catálogo
    @GetMapping({"/tienda", "/catalogo"})
    public String catalogo() {
        return "tienda/catalogo";
    }

    // OJO: si CarritoController ya tiene @GetMapping("/carrito"), borra este método
    // (dos métodos con la misma ruta hacen que la aplicación no arranque).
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

