package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import com.example.demo.Repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> obtenerTodas() {
        // SQL: SELECT * FROM categorias;
        return categoriaRepository.findAll();
    }

    @Override
    public Optional<Categoria> obtenerPorId(Long id) {
        // SQL: SELECT * FROM categorias WHERE id = 1;
        return categoriaRepository.findById(id);
    }

    @Override
    public List<Categoria> listar() {
        //SELECT *
        //FROM categorias;
        return categoriaRepository.findAll();
    }

    @Override
    public Optional<Categoria> buscarPorId(Long id) {
        /*
        SELECT *
        FROM categorias
        WHERE id = 1;*/
        return categoriaRepository.findById(id);
    }

    @Override
    public Categoria crear(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            //SQL: SELECT COUNT(*) FROM categorias WHERE nombre = 'Ficcion';
            throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }
        // SQL: INSERT INTO categorias (nombre, descripcion) VALUES ('Ficcion', 'Libros de ficcion');
        return categoriaRepository.save(categoria);
    }

    @Override
    public Optional<Categoria> actualizar(Long id, Categoria datos) {
        // SQL: SELECT * FROM categorias WHERE id = 1;
        return categoriaRepository.findById(id).map(cat -> {
            cat.setNombre(datos.getNombre());
            cat.setDescripcion(datos.getDescripcion());
            // SQL: UPDATE categorias SET nombre = 'Ciencia', descripcion = 'Libros cientificos' WHERE id = 1;
            return categoriaRepository.save(cat);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        // SQL: SELECT COUNT(*) FROM categorias WHERE id = 1;
        if (!categoriaRepository.existsById(id)) return false;
        // SQL: DELETE FROM categorias WHERE id = 1;
        categoriaRepository.deleteById(id);
        return true;
    }
}