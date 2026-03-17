package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    List<Categoria> obtenerTodas();

    Optional<Categoria> obtenerPorId(Long id);

    List<Categoria> listar();

    Optional<Categoria> buscarPorId(Long id);

    Categoria crear(Categoria categoria);

    Optional<Categoria> actualizar(Long id, Categoria categoria);

    boolean eliminar(Long id);
}