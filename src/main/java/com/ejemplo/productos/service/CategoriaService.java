package com.ejemplo.productos.service;

import com.ejemplo.productos.model.Categoria;
import com.ejemplo.productos.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> obtenerPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return categoriaRepository.findById(id);
    }

    public void guardarCategoria(Categoria c) {

        if (c == null) {
            throw new IllegalArgumentException("La categoría no puede ser null");
        }

        if (c.getNombre() == null || c.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        // Normalizar nombre
        c.setNombre(c.getNombre().toUpperCase());

        categoriaRepository.save(c);
    }

    public void actualizarCategoria(Categoria c) {

        if (c == null) {
            throw new IllegalArgumentException("La categoría no puede ser null");
        }

        if (c.getId() == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }

        if (c.getNombre() == null || c.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        // Validar que la categoría existe
        categoriaRepository.findById(c.getId())
                .orElseThrow(() -> new IllegalArgumentException("La categoría no existe"));

        c.setNombre(c.getNombre().toUpperCase());

        categoriaRepository.save(c);
    }

    public void eliminarCategoria(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }

        categoriaRepository.deleteById(id);
    }
}