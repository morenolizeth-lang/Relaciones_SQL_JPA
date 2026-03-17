package com.example.demo.Service;

import com.example.demo.Model.Usuario;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> listar() {
        // SQL: SELECT * FROM usuario;
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        // SQL: SELECT * FROM usuario WHERE id = 1;
        return usuarioRepository.findById(id);
    }

    @Override
    public Usuario crear(Usuario usuario) {
        // SQL: SELECT COUNT(*) FROM usuario WHERE correo = 'juan@gmail.com';
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            throw new RuntimeException("Ya existe un usuario con el correo: " + usuario.getCorreo());
        }
        // SQL: INSERT INTO usuario (nombre, correo) VALUES ('Juan Pérez', 'juan@gmail.com');
        return usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> actualizar(Long id, Usuario datos) {
        // SQL: SELECT * FROM usuario WHERE id = 1;
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(datos.getNombre());
            usuario.setCorreo(datos.getCorreo());
            // SQL: UPDATE usuario SET nombre = 'Juan Lopez', correo = 'juanlopez@gmail.com' WHERE id = 1
            return usuarioRepository.save(usuario);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM usuario WHERE id = 1;
        if (!usuarioRepository.existsById(id)) return false;
        // SQL: DELETE FROM usuario WHERE id = 1;
        usuarioRepository.deleteById(id);
        return true;
    }
}