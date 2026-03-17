package com.example.demo.Service;

import com.example.demo.Model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listar();

    Optional<Usuario> buscarPorId(Long id);

    Usuario crear(Usuario usuario);

    Optional<Usuario> actualizar(Long id, Usuario usuario);

    boolean eliminar(Long id);
}