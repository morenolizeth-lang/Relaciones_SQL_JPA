package com.example.demo.Controller;

import com.example.demo.Model.Usuario;
import com.example.demo.Service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioContoller {

    private final UsuarioService usuarioService;

    public UsuarioContoller(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET /api/listarUsuarios
    // SQL: SELECT * FROM usuario;
    @GetMapping("/listarUsuarios")
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(usuarioService.listar());
    }

    // GET /api/buscarUsuario/1
    // SQL: SELECT * FROM usuario WHERE id = 1;
    @GetMapping("/buscarUsuario/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/registrarUsuario
    // SQL: INSERT INTO usuario (nombre, correo) VALUES ('Juan Pérez', 'juan@gmail.com');
    @PostMapping("/registrarUsuario")
    public ResponseEntity<?> crear(@RequestBody Usuario usuario) {
        try {
            Usuario nuevo = usuarioService.crear(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/actualizarUsuario/1
    // SQL: UPDATE usuario SET nombre = 'Juan Lopez', correo = 'juanlopez@gmail.com' WHERE id = 1;
    @PutMapping("/actualizarUsuario/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario datos) {
        return usuarioService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/eliminarUsuario/1
    // SQL: DELETE FROM usuario WHERE id = 1;
    @DeleteMapping("/eliminarUsuario/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!usuarioService.eliminar(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}