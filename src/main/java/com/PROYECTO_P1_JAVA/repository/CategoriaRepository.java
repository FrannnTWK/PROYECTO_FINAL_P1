package com.PROYECTO_P1_JAVA.repository;

import com.PROYECTO_P1_JAVA.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByEstado(Boolean estado);
}
