package com.example.demo.Repository;

import com.example.demo.Model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    //SQL: SELECT EXISTS (
    //    SELECT 1
    //    FROM usuario
    //    WHERE correo = ?
    //);
    boolean existsByCorreo(String correo);
}