package com.PROYECTO_P1_JAVA.controller;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
@RequestMapping("/admin/productos")
public class ProductoController {
    private final List<ProductoItem> productosDemo = new ArrayList<>();
    private final List<CategoriaItem> categoriasDemo = new ArrayList<>();

    public ProductoController() {
        categoriasDemo.add(new CategoriaItem(1L, "Periféricos"));
        categoriasDemo.add(new CategoriaItem(2L, "Monitores"));
    }
    @GetMapping
    public String listar(@RequestParam(name = "idCategoria", required = false) Long idCategoria,
     @RequestParam(name = "nivelStock", required = false) String nivelStock,
      Model model) {
        List<ProductoItem> filtrados = new ArrayList<>();
        for (ProductoItem p : productosDemo) {
            boolean okCategoria = idCategoria == null
                    || (p.getCategoria() != null && idCategoria.equals(p.getCategoria().getIdCategoria()));
            boolean okStock = nivelStock == null || nivelStock.isBlank()
                    || p.getNivelStock().equalsIgnoreCase(nivelStock);
            if (okCategoria && okStock) {
                filtrados.add(p);
            }
        }
        model.addAttribute("productos", filtrados);
        model.addAttribute("categorias", categoriasDemo); 
        model.addAttribute("idCategoria", idCategoria);
        model.addAttribute("nivelStock", nivelStock == null ? "" : nivelStock);
        return "admin/productos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormNuevo(Model model) {
        model.addAttribute("producto", new ProductoItem());
        model.addAttribute("categorias", categoriasDemo);
        return "admin/productos/form";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable("id") Long id, Model model) {
        ProductoItem p = buscarPorId(id); 
        if (p == null) {
            return "redirect:/admin/productos";
        }
        model.addAttribute("producto", p);
        model.addAttribute("categorias", categoriasDemo);
        return "admin/productos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("producto") ProductoItem producto, Model model) {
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
        if (producto.getCategoria() == null || producto.getCategoria().getIdCategoria() == null) {
            errores.add("Debes seleccionar una categoría.");
        }
        if (!errores.isEmpty()) {
            model.addAttribute("errores", errores);
            model.addAttribute("categorias", categoriasDemo);
            return "admin/productos/form";
        }
        for (CategoriaItem c : categoriasDemo) {
            if (c.getIdCategoria().equals(producto.getCategoria().getIdCategoria())) {
                producto.setCategoria(c);
                break;
            }
        }

        if (producto.getIdProducto() == null) {
            long siguienteId = 1L;
            for (ProductoItem p : productosDemo) {
                if (p.getIdProducto() >= siguienteId) {
                    siguienteId = p.getIdProducto() + 1;
                }
            }
            producto.setIdProducto(siguienteId);
            productosDemo.add(producto);
        } else {
            for (int i = 0; i < productosDemo.size(); i++) {
                if (productosDemo.get(i).getIdProducto().equals(producto.getIdProducto())) {
                    productosDemo.set(i, producto);
                    break;
                }
            }
        }
        return "redirect:/admin/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        productosDemo.removeIf(p -> p.getIdProducto().equals(id));
        return "redirect:/admin/productos";
    }

    private ProductoItem buscarPorId(Long id) {
        for (ProductoItem p : productosDemo) {
            if (p.getIdProducto().equals(id)) {
                return p;
            }
        }
        return null;
    }
    public static class CategoriaItem {
        private Long idCategoria;
        private String nombre;

        public CategoriaItem() {
        }

        public CategoriaItem(Long idCategoria, String nombre) {
            this.idCategoria = idCategoria;
            this.nombre = nombre;
        }

        public Long getIdCategoria() { return idCategoria; }
        public void setIdCategoria(Long idCategoria) { this.idCategoria = idCategoria; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
    }

    public static class ProductoItem {
        private Long idProducto;
        private String codigo;
        private String nombre;
        private String marca;
        private String modelo;
        private Double precio;
        private Integer stock;
        private Boolean estado = true;
        private CategoriaItem categoria = new CategoriaItem();

        public ProductoItem() {
        }
        public ProductoItem(Long idProducto, String codigo, String nombre, String marca, String modelo,
                            Double precio, Integer stock, Boolean estado, CategoriaItem categoria) {
            this.idProducto = idProducto;
            this.codigo = codigo;
            this.nombre = nombre;
            this.marca = marca;
            this.modelo = modelo;
            this.precio = precio;
            this.stock = stock;
            this.estado = estado;
            this.categoria = categoria;
        }
        public String getNivelStock() {
            if (stock == null || stock == 0) {
                return "Agotado";
            }
            return stock < 10 ? "Poco" : "Bien";
        }

        public Long getIdProducto() { return idProducto; }
        public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }
        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getMarca() { return marca; }
        public void setMarca(String marca) { this.marca = marca; }
        public String getModelo() { return modelo; }
        public void setModelo(String modelo) { this.modelo = modelo; }
        public Double getPrecio() { return precio; }
        public void setPrecio(Double precio) { this.precio = precio; }
        public Integer getStock() { return stock; }
        public void setStock(Integer stock) { this.stock = stock; }
        public Boolean getEstado() { return estado; }
        public void setEstado(Boolean estado) { this.estado = estado; }
        public CategoriaItem getCategoria() { return categoria; }
        public void setCategoria(CategoriaItem categoria) { this.categoria = categoria; }
    }
}