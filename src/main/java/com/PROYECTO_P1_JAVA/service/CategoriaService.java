package com.PROYECTO_P1_JAVA.service;

import com.PROYECTO_P1_JAVA.model.Categoria;
import com.PROYECTO_P1_JAVA.repository.CategoriaRepository;
import com.PROYECTO_P1_JAVA.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public CategoriaService(CategoriaRepository categoriaRepository,
                            ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    public List<Categoria> listarPorEstado(Boolean estado) {
        return categoriaRepository.findByEstado(estado);
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + id));
    }

    public Categoria guardar(Categoria c) {
        return categoriaRepository.save(c);
    }

    public void eliminar(Long id) {
        long cantidad = productoRepository.countByCategoriaIdCategoria(id);
        if (cantidad > 0) {
            throw new IllegalStateException(
                "No se puede eliminar: la categoría tiene " + cantidad + " producto(s).");
        }
        categoriaRepository.deleteById(id);
    }

    public long contar() {
        return categoriaRepository.count();
    }
}