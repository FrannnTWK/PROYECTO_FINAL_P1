package com.PROYECTO_P1_JAVA.controller;

import java.io.IOException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.PROYECTO_P1_JAVA.model.Producto;
import com.PROYECTO_P1_JAVA.repository.ProductoRepositoryrei;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CarritoController {

    private final ProductoRepositoryrei productoRepositoryrei;

    public CarritoController(ProductoRepositoryrei productoRepositoryrei) {
        this.productoRepositoryrei = productoRepositoryrei;
    }

    @GetMapping("/")
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoRepositoryrei.findAll());
        return "indexrei";
    }

    @GetMapping("/img")
    public void mostrarImagen(@RequestParam("id") Integer id, HttpServletResponse response) throws IOException {
        Producto producto = productoRepositoryrei.findById(id).orElse(null);
        if (producto != null && producto.getFoto() != null) {
            response.setContentType("image/jpeg");
            response.getOutputStream().write(producto.getFoto());
            response.getOutputStream().flush();
        }
    }
}