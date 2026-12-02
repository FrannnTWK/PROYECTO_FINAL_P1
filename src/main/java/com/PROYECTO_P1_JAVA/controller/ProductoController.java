package com.PROYECTO_P1_JAVA.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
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
import com.PROYECTO_P1_JAVA.model.Producto;
import com.PROYECTO_P1_JAVA.service.CategoriaService;
import com.PROYECTO_P1_JAVA.service.ProductoService;

@Controller
@RequestMapping("/admin/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    
    @GetMapping
    public String listar(@RequestParam(name = "idCategoria", required = false) Long idCategoria,
                         @RequestParam(name = "nivelStock", required = false) String nivelStock,
                         Model model) {

        String nivel = (nivelStock == null || nivelStock.isBlank()) ? null : nivelStock;

        model.addAttribute("productos", productoService.filtrar(idCategoria, nivel));
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("idCategoria", idCategoria);
        model.addAttribute("nivelStock", nivel == null ? "" : nivel);
        return "admin/productos/lista";
    }

    
    @GetMapping("/nuevo")
    public String mostrarFormNuevo(Model model) {
        Producto producto = new Producto();
        producto.setCategoria(new Categoria()); // para que *{categoria.idCategoria} no falle
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "admin/productos/form";
    }

    
    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable("id") Long id, Model model,
                                    RedirectAttributes redirect) {
        Producto producto = productoService.buscarPorId(id);
        if (producto == null) {
            redirect.addFlashAttribute("error", "El producto no existe.");
            return "redirect:/admin/productos";
        }
        if (producto.getCategoria() == null) {
            producto.setCategoria(new Categoria());
        }
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "admin/productos/form";
    }

    
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("producto") Producto producto, Model model,
                          RedirectAttributes redirect) {

        List<String> errores = new ArrayList<>();

        if (producto.getCodigo() == null || producto.getCodigo().isBlank()) {
            errores.add("El código es obligatorio.");
        }
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            errores.add("El nombre es obligatorio.");
        }
        if (producto.getPrecio() == null || producto.getPrecio() < 0) {
            errores.add("El precio no puede ser negativo.");
        }
        if (producto.getStock() == null || producto.getStock() < 0) {
            errores.add("El stock no puede ser negativo.");
        }

        
        Categoria categoria = null;
        if (producto.getCategoria() == null || producto.getCategoria().getIdCategoria() == null) {
            errores.add("Debes seleccionar una categoría.");
        } else {
            categoria = categoriaService.buscarPorId(producto.getCategoria().getIdCategoria());
            if (categoria == null) {
                errores.add("La categoría seleccionada no existe.");
            }
        }

        if (!errores.isEmpty()) {
            return volverAlFormulario(producto, errores, model);
        }

        producto.setCodigo(producto.getCodigo().trim());
        producto.setNombre(producto.getNombre().trim());
        producto.setCategoria(categoria);
        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }

        try {
            productoService.guardar(producto);
        } catch (DataIntegrityViolationException e) {
            
            errores.add("Ya existe un producto con el código \"" + producto.getCodigo() + "\".");
            return volverAlFormulario(producto, errores, model);
        }

        redirect.addFlashAttribute("mensaje", "Producto guardado correctamente.");
        return "redirect:/admin/productos";
    }

    
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id, RedirectAttributes redirect) {
        try {
            productoService.eliminar(id);
            redirect.addFlashAttribute("mensaje", "Producto eliminado.");
        } catch (DataIntegrityViolationException e) {
            redirect.addFlashAttribute("error",
                    "No se puede eliminar: el producto está siendo usado en otros registros.");
        }
        return "redirect:/admin/productos";
    }

    
    private String volverAlFormulario(Producto producto, List<String> errores, Model model) {
        if (producto.getCategoria() == null) {
            producto.setCategoria(new Categoria());
        }
        model.addAttribute("producto", producto);
        model.addAttribute("errores", errores);
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "admin/productos/form";
    }
}
