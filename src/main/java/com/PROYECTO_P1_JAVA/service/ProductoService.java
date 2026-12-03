package com.PROYECTO_P1_JAVA.service;

import com.PROYECTO_P1_JAVA.model.Producto;
import com.PROYECTO_P1_JAVA.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    // Francis: aqui se filtra por categoria o nivel de stock que seran agotado, poco y bien. ya saben.
    
    
    public List<Producto> filtrar(Long idCategoria, String nivelStock) {
        List<Producto> lista = (idCategoria != null)
                ? productoRepository.findByCategoriaIdCategoria(idCategoria)
                : productoRepository.findAll();

        if (nivelStock != null && !nivelStock.isBlank()) {
            lista = lista.stream()
                    .filter(p -> p.getNivelStock().equalsIgnoreCase(nivelStock))
                    .toList();
        }
        return lista;
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
    }

    public Producto guardar(Producto p) {
        return productoRepository.save(p);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    public long contar() {
        return productoRepository.count();
    }

    public Integer stockTotal() {
        return productoRepository.sumarStock();
    }

    public Double valorInventario() {
        return productoRepository.calcularValorInventario();
    }
}