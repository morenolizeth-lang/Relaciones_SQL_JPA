package com.example.demo.Repository;

import com.example.demo.Model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    //SQL: SELECT EXISTS (SELECT 1 FROM categorias WHERE nombre = 'valor');
    boolean existsByNombre(String nombre);
}