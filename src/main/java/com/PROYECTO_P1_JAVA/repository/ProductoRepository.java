package com.PROYECTO_P1_JAVA.repository;

import com.PROYECTO_P1_JAVA.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoriaIdCategoria(Long idCategoria);

    long countByCategoriaIdCategoria(Long idCategoria);
    
    @Query("SELECT COALESCE(SUM(p.stock), 0) FROM Producto p")
    Integer sumarStock();

    @Query("SELECT COALESCE(SUM(p.precio * p.stock), 0) FROM Producto p")
    Double calcularValorInventario();
    
}
