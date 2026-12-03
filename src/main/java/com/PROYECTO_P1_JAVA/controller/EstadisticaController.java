package com.PROYECTO_P1_JAVA.controller;

import com.PROYECTO_P1_JAVA.service.EstadisticaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EstadisticaController {

    private final EstadisticaService estadisticaService;

    public EstadisticaController(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    // "/admin" (desde el login) y "/admin/estadisticas" (desde el sidebar) muestran lo mismo
    @GetMapping({"/admin", "/admin/estadisticas"})
    public String mostrarEstadisticas(Model model) {
        model.addAttribute("totalProductos", estadisticaService.totalProductos());
        model.addAttribute("stockTotal", estadisticaService.stockTotal());
        model.addAttribute("valorInventario", estadisticaService.valorInventario());
        model.addAttribute("totalCategorias", estadisticaService.totalCategorias());
        return "admin/estadisticas";
    }
}

