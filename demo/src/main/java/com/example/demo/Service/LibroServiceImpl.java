package com.example.demo.Service;

import com.example.demo.Model.Libro;
import com.example.demo.Repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;

    public LibroServiceImpl(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    public List<Libro> listar() {
        // SQL: SELECT * FROM libros;
        return libroRepository.findAll();
    }

    @Override
    public Optional<Libro> buscarPorId(Long id) {
        // SQL: SELECT * FROM libros WHERE id = 1;
        return libroRepository.findById(id);
    }

    @Override
    public Libro crear(Libro libro) {
        // SQL: SELECT COUNT(*) FROM libros WHERE titulo = 'El Quijote';
        if (libroRepository.existsByTitulo(libro.getTitulo())) {
            throw new RuntimeException("Ya existe un libro con el título: " + libro.getTitulo());
        }
        // SQL: INSERT INTO libros (titulo, autor, anio_publicacion, categoria_id) VALUES ('El Quijote', 'Cervantes', 1605, 1);
        return libroRepository.save(libro);
    }

    @Override
    public Optional<Libro> actualizar(Long id, Libro datos) {
        // SQL: SELECT * FROM libros WHERE id = 1;
        return libroRepository.findById(id).map(libro -> {
            libro.setTitulo(datos.getTitulo());
            libro.setAutor(datos.getAutor());
            libro.setAnioPublicacion(datos.getAnioPublicacion());
            libro.setCategoria(datos.getCategoria());
            // SQL: UPDATE libros SET titulo = 'El Quijote II', autor = 'Cervantes', anio_publicacion = 1615, categoria_id = 1 WHERE id = 1;
            return libroRepository.save(libro);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM libros WHERE id = 1;
        if (!libroRepository.existsById(id)) return false;
        // SQL: DELETE FROM libros WHERE id = 1;
        libroRepository.deleteById(id);
        return true;
    }
}