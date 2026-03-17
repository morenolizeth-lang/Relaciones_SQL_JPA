package com.example.demo.Service;

import com.example.demo.Model.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroService {

    List<Libro> listar();

    Optional<Libro> buscarPorId(Long id);

    Libro crear(Libro libro);

    Optional<Libro> actualizar(Long id, Libro libro);

    boolean eliminar(Long id);
}