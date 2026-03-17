package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Model.Usuario;
import com.example.demo.Repository.PerfilUsuarioRepository;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilUsuarioServiceImpl implements PerfilUsuarioService {

    private final PerfilUsuarioRepository perfilUsuarioRepository;
    private final UsuarioRepository usuarioRepository;

    public PerfilUsuarioServiceImpl(PerfilUsuarioRepository perfilUsuarioRepository,
                                    UsuarioRepository usuarioRepository) {
        this.perfilUsuarioRepository = perfilUsuarioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<PerfilUsuario> listar() {
        // SQL: SELECT * FROM perfiles_usuario;
        return perfilUsuarioRepository.findAll();
    }

    @Override
    public Optional<PerfilUsuario> buscarPorId(Long id) {
        // SQL: SELECT * FROM perfiles_usuario WHERE id = 1;
        return perfilUsuarioRepository.findById(id);
    }

    @Override
    public PerfilUsuario crear(PerfilUsuario perfilUsuario) {

        // SQL: SELECT * FROM usuario WHERE id = 1;
        // Busca el usuario completo en la base de datos por su id
        Usuario usuario = usuarioRepository.findById(perfilUsuario.getUsuario().getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: "
                        + perfilUsuario.getUsuario().getId()));

        // SQL: SELECT COUNT(*) FROM perfiles_usuario WHERE documento = '123456789';
        if (perfilUsuarioRepository.existsByDocumento(perfilUsuario.getDocumento())) {
            throw new RuntimeException("Ya existe un perfil con el documento: "
                    + perfilUsuario.getDocumento());
        }

        // SQL: SELECT COUNT(*) FROM perfiles_usuario WHERE usuario_id = 1;
        if (perfilUsuarioRepository.existsByUsuarioId(usuario.getId())) {
            throw new RuntimeException("El usuario ya tiene un perfil asignado");
        }

        // Asigna el usuario completo (con nombre y correo) al perfil
        perfilUsuario.setUsuario(usuario);

        // SQL: INSERT INTO perfiles_usuario (documento, telefono, usuario_id) VALUES ('123456789', '3001234567', 1);
        return perfilUsuarioRepository.save(perfilUsuario);
    }

    @Override
    public Optional<PerfilUsuario> actualizar(Long id, PerfilUsuario datos) {
        // SQL: SELECT * FROM perfiles_usuario WHERE id = 1;
        return perfilUsuarioRepository.findById(id).map(perfil -> {

            // SQL: SELECT * FROM usuario WHERE id = 1;
            // Busca el usuario completo también al actualizar
            Usuario usuario = usuarioRepository.findById(datos.getUsuario().getId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: "
                            + datos.getUsuario().getId()));

            perfil.setDocumento(datos.getDocumento());
            perfil.setTelefono(datos.getTelefono());
            perfil.setUsuario(usuario);
            // SQL: UPDATE perfiles_usuario SET documento = '987654321', telefono = '3009876543', usuario_id = 1 WHERE id = 1;
            return perfilUsuarioRepository.save(perfil);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM perfiles_usuario WHERE id = 1;
        if (!perfilUsuarioRepository.existsById(id)) return false;

        // Busca el perfil completo
        PerfilUsuario perfil = perfilUsuarioRepository.findById(id).get();

        // Rompe la relación desde el usuario antes de eliminar
        Usuario usuario = perfil.getUsuario();
        usuario.setPerfil(null);
        usuarioRepository.save(usuario);

        // SQL: DELETE FROM perfiles_usuario WHERE id = 1;
        perfilUsuarioRepository.deleteById(id);
        return true;
    }
}