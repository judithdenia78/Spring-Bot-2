package com.ejemplo.productos.service;

import com.ejemplo.productos.model.Categoria;
import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.repository.CategoriaRepository;
import com.ejemplo.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return productoRepository.findById(id);
    }

    public void guardarProducto(Producto p) {

        if (p == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }

        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (p.getCategoria() == null || p.getCategoria().getId() == null) {
            throw new IllegalArgumentException("El producto debe tener una categoría válida");
        }


        Categoria categoria = categoriaRepository.findById(p.getCategoria().getId())
                .orElseThrow(() -> new IllegalArgumentException("La categoría no existe"));


        p.setNombre(p.getNombre().toUpperCase());


        p.setCategoria(categoria);

        productoRepository.save(p);
    }

    public void actualizarProducto(Producto p) {

        if (p == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }

        if (p.getId() == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }

        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        if (p.getCategoria() == null || p.getCategoria().getId() == null) {
            throw new IllegalArgumentException("El producto debe tener una categoría válida");
        }


        Categoria categoria = categoriaRepository.findById(p.getCategoria().getId())
                .orElseThrow(() -> new IllegalArgumentException("La categoría no existe"));

        p.setNombre(p.getNombre().toUpperCase());
        p.setCategoria(categoria);

        productoRepository.save(p);
    }

    public void eliminarProducto(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        productoRepository.deleteById(id);
    }
}