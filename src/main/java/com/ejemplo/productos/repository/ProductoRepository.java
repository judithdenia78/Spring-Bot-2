package com.ejemplo.productos.repository;

import com.ejemplo.productos.model.Producto;
<<<<<<< HEAD
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    //Ejercicio 1
    @Nullable
    List<Producto> findByPrecioLessThan(double precio);

    //Ejercicio 2
    @Nullable
    List<Producto> findByPrecioGreaterThan(double precio);

    //Ejercicio 3
    @Nullable
    List<Producto> findByNombre(String nombre);

    //Ejercicio 4
    @Nullable
    List<Producto> findByNombreContaining(String nombre);

    //Ejercicio 5
    @Nullable
    List<Producto> findByNombreStartingWith(String nombre);

    //Ejercicio 6
    @Nullable
    List<Producto> findByNombreEndingWith(String nombre);

    //Ejercicio 7
    @Nullable
    List<Producto> findByCategoria(String nombreComponente);

    //Ejercicio 8
    @Nullable
    List<Producto> findByCategoriaAndPrecioGreaterThan(String nombreCat, double precioNum);

    //Ejercicio 9
    @Nullable
    List<Producto> findByCategoriaAndPrecioLessThan100(String nombreCat, double precioNum);

    //Ejercicio 10
    @Nullable
    List<Producto> findByCategoriaAndNombreContains(String categoria, String nombre);

    //Ejercicio 11
    @Nullable
    List<Producto> findByCategoriaAndPrecioLessThan(String categoria, double precioNum);

    //Ejercicio 12
    @Nullable
    List<Producto> findByCategoriaAndPrecioAsc(String categoria, double precioNum);

    //Ejercicio 13
    @Nullable
    List<Producto> findByCategoriaAndPrecioDesc(String categoria, double precioNum);

    //Ejercicio 14
    @Nullable
    List<Producto> findByPrecioBetween(double precioMin, double precioMax);

    //Ejercicio 15
    @Nullable
    List<Producto> findByCategoriaAndPrecioGreaterThan100(String categoria, double precioNum);

=======
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
>>>>>>> e7411784e5c7b9b2344dbd9e965ebf3f3e07b3b3
}