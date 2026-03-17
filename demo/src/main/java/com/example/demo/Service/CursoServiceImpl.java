package com.example.demo.Service;

import com.example.demo.Model.Curso;
import com.example.demo.Model.Estudiante;
import com.example.demo.Repository.CursoRepository;
import com.example.demo.Repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;
    private final EstudianteRepository estudianteRepository;

    public CursoServiceImpl(CursoRepository cursoRepository,
                            EstudianteRepository estudianteRepository) {
        this.cursoRepository = cursoRepository;
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public List<Curso> listar() {
        // SQL: SELECT * FROM cursos;
        return cursoRepository.findAll();
    }

    @Override
    public Optional<Curso> buscarPorId(Long id) {
        // SQL: SELECT * FROM cursos WHERE id = 1;
        return cursoRepository.findById(id);
    }

    @Override
    public Curso crear(Curso curso) {
        // SQL: SELECT COUNT(*) FROM cursos WHERE nombre = 'Matematicas';
        if (cursoRepository.existsByNombre(curso.getNombre())) {
            throw new RuntimeException("Ya existe un curso con el nombre: " + curso.getNombre());
        }

        if (curso.getEstudiantes() != null && !curso.getEstudiantes().isEmpty()) {
            // SQL: SELECT * FROM estudiantes WHERE id = ?; (por cada estudiante)
            Set<Estudiante> estudiantesCompletos = curso.getEstudiantes().stream()
                    .map(e -> estudianteRepository.findById(e.getId())
                            .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + e.getId())))
                    .collect(Collectors.toSet());
            curso.setEstudiantes(estudiantesCompletos);
        }

        // SQL: INSERT INTO cursos (nombre, creditos) VALUES ('Matematicas', 3);
        // SQL: INSERT INTO estudiante_curso (curso_id, estudiante_id) VALUES (1, 1); (por cada estudiante)
        return cursoRepository.save(curso);
    }

    @Override
    public Optional<Curso> actualizar(Long id, Curso datos) {
        // SQL: SELECT * FROM cursos WHERE id = 1;
        return cursoRepository.findById(id).map(curso -> {
            curso.setNombre(datos.getNombre());
            curso.setCreditos(datos.getCreditos());
            // SQL: UPDATE cursos SET nombre = 'Matematicas Avanzadas', creditos = 4 WHERE id = 1;
            return cursoRepository.save(curso);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM cursos WHERE id = 1;
        if (!cursoRepository.existsById(id)) return false;
        // SQL: DELETE FROM cursos WHERE id = 1;
        cursoRepository.deleteById(id);
        return true;
    }
}