package com.PROYECTO_P1_JAVA.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.PROYECTO_P1_JAVA.model.Categoria;
import com.PROYECTO_P1_JAVA.service.CategoriaService;

@Controller
@RequestMapping("/admin/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    
    @GetMapping
    public String listar(@RequestParam(name = "estado", required = false) Boolean estado, Model model) {
        if (estado != null) {
            model.addAttribute("categorias", categoriaService.listarPorEstado(estado));
        } else {
            model.addAttribute("categorias", categoriaService.listarTodas());
        }
        model.addAttribute("estadoSeleccionado", estado);
        return "admin/categorias/lista";
    }

    
    @GetMapping("/nuevo")
    public String mostrarFormNuevo(Model model) {
        Categoria categoria = new Categoria();
        categoria.setEstado(true); 
        model.addAttribute("categoria", categoria);
        return "admin/categorias/form";
    }

    
    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Categoria categoria = categoriaService.buscarPorId(id);
        if (categoria == null) {
            redirectAttributes.addFlashAttribute("error", "La categoría no fue encontrada.");
            return "redirect:/admin/categorias";
        }
        model.addAttribute("categoria", categoria);
        return "admin/categorias/form";
    }

    
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("categoria") Categoria categoria, Model model,
                          RedirectAttributes redirectAttributes) {
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            model.addAttribute("error", "El nombre de la categoría es obligatorio.");
            return "admin/categorias/form";
        }
        if (categoria.getEstado() == null) {
            categoria.setEstado(true);
        }
        categoriaService.guardar(categoria);
        redirectAttributes.addFlashAttribute("exito", "Categoría guardada correctamente.");
        return "redirect:/admin/categorias";
    }

    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.eliminar(id);
            redirectAttributes.addFlashAttribute("exito", "Categoría eliminada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "No se puede eliminar la categoría porque tiene productos asociados.");
        }
        return "redirect:/admin/categorias";
    }
}
