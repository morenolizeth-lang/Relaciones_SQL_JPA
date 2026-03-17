package com.example.demo.Service;

import com.example.demo.Model.Curso;
import com.example.demo.Model.Estudiante;
import com.example.demo.Repository.CursoRepository;
import com.example.demo.Repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository,
                                 CursoRepository cursoRepository) {
        this.estudianteRepository = estudianteRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    public List<Estudiante> listar() {
        // SQL: SELECT * FROM estudiantes;
        return estudianteRepository.findAll();
    }

    @Override
    public Optional<Estudiante> buscarPorId(Long id) {
        // SQL: SELECT * FROM estudiantes WHERE id = 1;
        return estudianteRepository.findById(id);
    }

    @Override
    public Estudiante crear(Estudiante estudiante) {
        // SQL: SELECT COUNT(*) FROM estudiantes WHERE correo = 'juan@gmail.com';
        if (estudianteRepository.existsByCorreo(estudiante.getCorreo())) {
            throw new RuntimeException("Ya existe un estudiante con el correo: " + estudiante.getCorreo());
        }
        // SQL: INSERT INTO estudiantes (nombre, correo) VALUES ('Juan Pérez', 'juan@gmail.com');
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Optional<Estudiante> actualizar(Long id, Estudiante datos) {
        // SQL: SELECT * FROM estudiantes WHERE id = 1;
        return estudianteRepository.findById(id).map(estudiante -> {
            estudiante.setNombre(datos.getNombre());
            estudiante.setCorreo(datos.getCorreo());
            // SQL: UPDATE estudiantes SET nombre = 'Juan Lopez', correo = 'juanlopez@gmail.com' WHERE id = 1;
            return estudianteRepository.save(estudiante);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM estudiantes WHERE id = 1;
        if (!estudianteRepository.existsById(id)) return false;

        // Desinscribe el estudiante de todos sus cursos antes de eliminar
        // SQL: SELECT * FROM estudiantes WHERE id = 1;
        Estudiante estudiante = estudianteRepository.findById(id).get();
        // SQL: DELETE FROM estudiante_curso WHERE estudiante_id = 1;
        estudiante.getCursos().clear();
        estudianteRepository.save(estudiante);

        // SQL: DELETE FROM estudiantes WHERE id = 1;
        estudianteRepository.deleteById(id);
        return true;
    }

    // Inscribir estudiante a un curso
    @Override
    public Estudiante inscribirCurso(Long estudianteId, Long cursoId) {
        // SQL: SELECT * FROM estudiantes WHERE id = 1;
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + estudianteId));

        // SQL: SELECT * FROM cursos WHERE id = 1;
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + cursoId));

        // SQL: SELECT * FROM estudiante_curso WHERE estudiante_id = 1 AND curso_id = 1;
        if (estudiante.getCursos().contains(curso)) {
            throw new RuntimeException("El estudiante ya está inscrito en este curso");
        }

        // SQL: INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (1, 1);
        estudiante.getCursos().add(curso);
        return estudianteRepository.save(estudiante);
    }

    // Desinscribir estudiante de un curso
    @Override
    public Estudiante desinscribirCurso(Long estudianteId, Long cursoId) {
        // SQL: SELECT * FROM estudiantes WHERE id = 1;
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + estudianteId));

        // SQL: SELECT * FROM cursos WHERE id = 1;
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + cursoId));

        // SQL: SELECT * FROM estudiante_curso WHERE estudiante_id = 1 AND curso_id = 1;
        if (!estudiante.getCursos().contains(curso)) {
            throw new RuntimeException("El estudiante no está inscrito en este curso");
        }

        // SQL: DELETE FROM estudiante_curso WHERE estudiante_id = 1 AND curso_id = 1;
        estudiante.getCursos().remove(curso);
        return estudianteRepository.save(estudiante);
    }
}