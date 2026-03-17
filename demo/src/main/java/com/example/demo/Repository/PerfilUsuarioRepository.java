package com.example.demo.Repository;

import com.example.demo.Model.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuario, Long> {
    //SELECT EXISTS (
    //    SELECT 1
    //    FROM perfiles_usuario
    //    WHERE documento = ?
    //);
    boolean existsByDocumento(String documento);


    //SELECT EXISTS (
    //    SELECT 1
    //    FROM perfiles_usuario
    //    WHERE usuario_id = ?
    //);
    boolean existsByUsuarioId(Long usuarioId); // evita duplicar perfil al mismo usuario
}