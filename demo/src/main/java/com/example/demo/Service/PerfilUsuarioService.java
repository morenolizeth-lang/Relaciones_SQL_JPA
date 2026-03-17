package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;
import java.util.List;
import java.util.Optional;

public interface PerfilUsuarioService {
    List<PerfilUsuario> listar();
    Optional<PerfilUsuario> buscarPorId(Long id);
    PerfilUsuario crear(PerfilUsuario perfilUsuario);
    Optional<PerfilUsuario> actualizar(Long id, PerfilUsuario perfilUsuario);
    boolean eliminar(Long id);
}