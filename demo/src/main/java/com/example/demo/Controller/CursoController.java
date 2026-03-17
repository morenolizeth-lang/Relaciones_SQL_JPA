package com.example.demo.Controller;

import com.example.demo.Model.Curso;
import com.example.demo.Service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    // GET /api/listarCursos
    // SQL: SELECT * FROM cursos;
    @GetMapping("/listarCursos")
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.listar());
    }

    // GET /api/buscarCurso/1
    // SQL: SELECT * FROM cursos WHERE id = 1;
    @GetMapping("/buscarCurso/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/registrarCurso
    // SQL: INSERT INTO cursos (nombre, creditos) VALUES ('Matematicas', 3);
    @PostMapping("/registrarCurso")
    public ResponseEntity<?> crear(@RequestBody Curso curso) {
        try {
            Curso nuevo = cursoService.crear(curso);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/actualizarCurso/1
    // SQL: UPDATE cursos SET nombre = 'Matematicas Avanzadas', creditos = 4 WHERE id = 1;
    @PutMapping("/actualizarCurso/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso datos) {
        return cursoService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/eliminarCurso/1
    // SQL: DELETE FROM cursos WHERE id = 1;
    @DeleteMapping("/eliminarCurso/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!cursoService.eliminar(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}