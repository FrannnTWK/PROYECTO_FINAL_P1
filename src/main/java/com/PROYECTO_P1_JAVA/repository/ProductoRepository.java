package com.PROYECTO_P1_JAVA.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.PROYECTO_P1_JAVA.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
