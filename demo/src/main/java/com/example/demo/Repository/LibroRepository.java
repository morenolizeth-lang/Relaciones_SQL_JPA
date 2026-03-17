package com.example.demo.Repository;

import com.example.demo.Model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    //SELECT EXISTS (
    //    SELECT 1
    //    FROM Libro
    //    WHERE titulo= ?
    //);
    boolean existsByTitulo(String titulo); // útil para validar duplicados
}
