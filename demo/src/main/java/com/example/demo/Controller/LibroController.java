package com.example.demo.Controller;

import com.example.demo.Model.Libro;
import com.example.demo.Service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Requerimiento funcional: RF-01 Listar libros
    @GetMapping("/Libro")
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(libroService.listar());
    }

    // Requerimiento funcional: RF-02 Buscar libro por ID
    @GetMapping("/Libro/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
        return libroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Requerimiento funcional: RF-03 Registrar libro
    @PostMapping("/Libro")
    public ResponseEntity<Libro> crear(@RequestBody Libro libro) {
        Libro nuevo = libroService.crear(libro);
        return ResponseEntity.status(201).body(nuevo);
    }

    // Requerimiento funcional: RF-04 Actualizar libro
    @PutMapping("/Libro/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro datos) {
        return libroService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Requerimiento funcional: RF-05 Eliminar libro
    @DeleteMapping("/Libro/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}