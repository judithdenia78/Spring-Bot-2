package com.ejemplo.productos.service;

import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.repository.ProductoRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;


    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public void guardarProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        } else {
            p.setNombre(p.getNombre().toUpperCase());
            if (p.getCategoria() == null) {
                throw new IllegalArgumentException("La categoría no puede estar vacía");
            } else {
                productoRepository.save(p);
            }
        }
    }

    public void actualizarProducto(Producto p) {
        //TODO falta el método actualizar/update en el repositorio.
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    //Método para encontrar los productos que valgan menos del precio establecido
    public @Nullable List<Producto> buscarProductosPrecioMenorQue(double precio) {
        if (precio != 0.0) {
            return productoRepository.findByPrecioLessThan(precio);
        } else {
            throw new IllegalArgumentException("El precio no puede ser 0 euros");
        }
    }

    //Ejercicio 2
    public @Nullable List<Producto> buscarProductosPrecioMayorQue(double precio) {
        if (precio != 0.0) {
            return productoRepository.findByPrecioGreaterThan(precio);
        } else {
            throw new IllegalArgumentException("El valor buscado no puede ser 0");
        }
    }
    //Ejercicio 3

    public List<Producto> buscarProducto(String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        } else {
            return productoRepository.findByNombre(nombre);
        }
    }

    //Ejercicio 4

    public List<Producto> buscarProductosContienePortatil(String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        } else {
            return productoRepository.findByNombreContaining(nombre);
        }
    }

    //Ejercicio 5

    public List<Producto> buscarProductosEmpiezaDisco(String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("La búsqueda no puede estar en blanco");
        } else {
            return productoRepository.findByNombreStartingWith(nombre);
        }
    }

    //Ejercicio 6
    public List<Producto> buscarProductoAcabaGB(String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("La búsqueda no puede estar en blanco");
        } else {
            return productoRepository.findByNombreEndingWith(nombre);
        }
    }

    //Ejercicio 7
    public List<Producto> buscarProductosComponentes(String nombreComponente) {
        if (nombreComponente.isEmpty() || nombreComponente.isBlank()) {
            throw new IllegalArgumentException("El nombre del componente no puede estar vacío");
        } else {
            return productoRepository.findByCategoria(nombreComponente);
        }
    }

    //Ejercicio 8
    public List<Producto> buscarPerifericoMenor100(String nombreCat, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (nombreCat.isEmpty() || nombreCat.isBlank()) {
            throw new IllegalArgumentException("La búsqueda no puede estar en blanco");
        } else if (precioNum == 0.0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioLessThan(nombreCat, precioNum);
        }
    }

    //Ejercicio 9
    public List<Producto> buscarAlmacenamientoDisco(String categoria, String nombre) {
        if (nombre.isEmpty() || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        } else if (categoria.isBlank() || categoria.isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío");
        } else {
            return productoRepository.findByCategoriaAndNombreContains(categoria, nombre);
        }
    }

    //Ejercicio 10
    public List<Producto> buscarRedesMenor100(String categoria, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (categoria.isBlank() || categoria.isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        } else if (precioNum == 0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioLessThan100(categoria, precioNum);
        }
    }

    //Ejercicio 11
    public List<Producto> buscarSSD0PrecioMenor30(String categoria, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (categoria.isBlank() || categoria.isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        } else if (precioNum == 0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioLessThan(categoria, precioNum);
        }
    }

    //Ejercicio 12
    public List<Producto> productosOrdenadosPrecioAsc(String categoria, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (categoria.isBlank() || categoria.isBlank()) {
            throw new IllegalArgumentException("La categoria no puede estar vacía");
        } else if (precioNum == 0.0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioAsc(categoria, precioNum);
        }
    }

    //Ejercicio13
    public List<Producto> portatilesOrdenadosPrecioDesc(String categoria, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (categoria.isBlank() || categoria.isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        } else if (precioNum == 0.0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioDesc(categoria, precioNum);
        }
    }

    //Ejercicio 14
    public List<Producto> productosEntre50y200(String precio1, String precio2) {
        double precioMin = Double.parseDouble(precio1);
        double precioMax = Double.parseDouble(precio2);
        if (precioMin == 0.0) {
            throw new IllegalArgumentException("El precio mínimo no puede ser 0.0");
        } else if (precioMax == 0.0 || precioMax < precioMin) {
            throw new IllegalArgumentException("El precio máximo no puede ser inferior al precio mínimo");
        } else {
            return productoRepository.findByPrecioBetween(precioMin, precioMax);
        }
    }

    //Ejercicio 15
    public List<Producto> componentesMayor100(String categoria, String precio) {
        double precioNum = Double.parseDouble(precio);
        if (categoria.isBlank() || categoria.isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        } else if (precioNum == 0.0) {
            throw new IllegalArgumentException("El precio no puede ser 0.0");
        } else {
            return productoRepository.findByCategoriaAndPrecioGreaterThan100(categoria, precioNum);
        }
    }
}
