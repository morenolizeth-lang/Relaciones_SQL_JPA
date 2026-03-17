package com.example.demo.Controller;

import com.example.demo.Model.Estudiante;
import com.example.demo.Service.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // GET /api/listarEstudiantes
    // SQL: SELECT * FROM estudiantes;
    @GetMapping("/listarEstudiantes")
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.listar());
    }

    // GET /api/buscarEstudiante/1
    // SQL: SELECT * FROM estudiantes WHERE id = 1;
    @GetMapping("/buscarEstudiante/{id}")
    public ResponseEntity<Estudiante> buscarPorId(@PathVariable Long id) {
        return estudianteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/registrarEstudiante
    // SQL: INSERT INTO estudiantes (nombre, correo) VALUES ('Juan Pérez', 'juan@gmail.com');
    @PostMapping("/registrarEstudiante")
    public ResponseEntity<?> crear(@RequestBody Estudiante estudiante) {
        try {
            Estudiante nuevo = estudianteService.crear(estudiante);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/actualizarEstudiante/1
    // SQL: UPDATE estudiantes SET nombre = 'Juan Lopez', correo = 'juanlopez@gmail.com' WHERE id = 1;
    @PutMapping("/actualizarEstudiante/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante datos) {
        return estudianteService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/eliminarEstudiante/1
    // SQL: DELETE FROM estudiantes WHERE id = 1;
    @DeleteMapping("/eliminarEstudiante/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!estudianteService.eliminar(id)) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    // POST /api/inscribirCurso/1/1
    // SQL: INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (1, 1);
    @PostMapping("/inscribirCurso/{estudianteId}/{cursoId}")
    public ResponseEntity<Estudiante> inscribirCurso(@PathVariable Long estudianteId,
                                                     @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.inscribirCurso(estudianteId, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE /api/desinscribirCurso/1/1
    // SQL: DELETE FROM estudiante_curso WHERE estudiante_id = 1 AND curso_id = 1;
    @DeleteMapping("/desinscribirCurso/{estudianteId}/{cursoId}")
    public ResponseEntity<Estudiante> desinscribirCurso(@PathVariable Long estudianteId,
                                                        @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.desinscribirCurso(estudianteId, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}