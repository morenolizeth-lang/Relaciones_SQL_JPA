package com.example.demo.Service;

import com.example.demo.Model.Estudiante;
import java.util.List;
import java.util.Optional;

public interface EstudianteService {
    List<Estudiante> listar();
    Optional<Estudiante> buscarPorId(Long id);
    Estudiante crear(Estudiante estudiante);
    Optional<Estudiante> actualizar(Long id, Estudiante estudiante);
    boolean eliminar(Long id);
    Estudiante inscribirCurso(Long estudianteId, Long cursoId);
    Estudiante desinscribirCurso(Long estudianteId, Long cursoId);
}