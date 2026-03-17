package com.example.demo.Controller;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Service.PerfilUsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PerfilUsuarioController {

    private final PerfilUsuarioService perfilUsuarioService;

    public PerfilUsuarioController(PerfilUsuarioService perfilUsuarioService) {
        this.perfilUsuarioService = perfilUsuarioService;
    }

    // GET /api/listarPerfiles
    // SQL: SELECT * FROM perfiles_usuario;
    @GetMapping("/listarPerfiles")
    public ResponseEntity<List<PerfilUsuario>> listar() {
        return ResponseEntity.ok(perfilUsuarioService.listar());
    }

    // GET /api/buscarPerfil/1
    // SQL: SELECT * FROM perfiles_usuario WHERE id = 1;
    @GetMapping("/buscarPerfil/{id}")
    public ResponseEntity<PerfilUsuario> buscarPorId(@PathVariable Long id) {
        return perfilUsuarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/registrarPerfil
    // SQL: INSERT INTO perfiles_usuario (documento, telefono, usuario_id) VALUES ('123456789', '3001234567', 1);
    @PostMapping("/registrarPerfil")
    public ResponseEntity<?> crear(@RequestBody PerfilUsuario perfilUsuario) {
        try {
            PerfilUsuario nuevo = perfilUsuarioService.crear(perfilUsuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/actualizarPerfil/1
    // SQL: UPDATE perfiles_usuario SET documento = '987654321', telefono = '3009876543', usuario_id = 1 WHERE id = 1;
    @PutMapping("/actualizarPerfil/{id}")
    public ResponseEntity<PerfilUsuario> actualizar(@PathVariable Long id, @RequestBody PerfilUsuario datos) {
        return perfilUsuarioService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/eliminarPerfil/1
    // SQL: DELETE FROM perfiles_usuario WHERE id = 1;
    @DeleteMapping("/eliminarPerfil/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!perfilUsuarioService.eliminar(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}