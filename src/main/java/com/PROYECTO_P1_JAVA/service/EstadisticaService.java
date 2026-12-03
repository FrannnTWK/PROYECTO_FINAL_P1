package com.PROYECTO_P1_JAVA.service;

import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public EstadisticaService(ProductoService productoService,
                              CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    public long totalProductos() {
        return productoService.contar();
    }

    public Integer stockTotal() {
        Integer total = productoService.stockTotal();
        return total == null ? 0 : total;
    }

    public Double valorInventario() {
        Double valor = productoService.valorInventario();
        return valor == null ? 0.0 : valor;
    }

    public long totalCategorias() {
        return categoriaService.contar();
    }
}
