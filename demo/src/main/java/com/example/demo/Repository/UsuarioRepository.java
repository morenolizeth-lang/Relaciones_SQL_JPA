package com.example.demo.Repository;

import com.example.demo.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    //SELECT EXISTS (
    //    SELECT 1
    //    FROM Usuario
    //    WHERE correo = ?
    //);
    boolean existsByCorreo(String correo);
}