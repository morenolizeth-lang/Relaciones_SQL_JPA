package com.example.demo.Repository;

import com.example.demo.Model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    //SQL: SELECT COUNT(*)
    //FROM categorias
    //WHERE nombre = ?;
    boolean existsByNombre(String nombre); // para validar duplicados
}

