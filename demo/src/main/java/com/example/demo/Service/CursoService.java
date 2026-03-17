package com.example.demo.Service;

import com.example.demo.Model.Curso;
import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listar();
    Optional<Curso> buscarPorId(Long id);
    Curso crear(Curso curso);
    Optional<Curso> actualizar(Long id, Curso curso);
    boolean eliminar(Long id);
}