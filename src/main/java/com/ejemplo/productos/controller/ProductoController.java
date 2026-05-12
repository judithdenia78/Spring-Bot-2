package com.ejemplo.productos.controller;

<<<<<<< HEAD

import com.ejemplo.productos.model.Categoria;
import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.service.CategoriaService;
=======
import com.ejemplo.productos.model.Producto;
>>>>>>> e7411784e5c7b9b2344dbd9e965ebf3f3e07b3b3
import com.ejemplo.productos.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

<<<<<<< HEAD
import java.util.Optional;

=======
>>>>>>> e7411784e5c7b9b2344dbd9e965ebf3f3e07b3b3
@Controller
@RequestMapping("/productos")
public class ProductoController {

<<<<<<< HEAD
    private final ProductoService productoService;
    private final CategoriaService categoriaService;


    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
=======
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
>>>>>>> e7411784e5c7b9b2344dbd9e965ebf3f3e07b3b3
    }

    @GetMapping
    public String listar(Model model) {
<<<<<<< HEAD
        model.addAttribute("productos", productoService.listarProductos());
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "productos";
    }

    //public String formulario() {
    //    return null;
    //}

    @PostMapping
    public String guardar(@ModelAttribute Producto producto) throws Exception {
        Optional<Categoria> categoria = categoriaService.obtenerPorId(producto.getCategoria().getId());
        if (categoria.isPresent()) {
            producto.setCategoria(categoria.get());
            productoService.guardarProducto(producto);
        } else {
            throw new Exception("La categoría no existe en la aplicación");
        }
        return "redirect:/productos";
    }

    //public String editar(@PathVariable Long id) {
    //    return null;
    //}

    //public String actualizar(@ModelAttribute Producto p) {
    //   return null;
    //}

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return "redirect:/productos";
    }

    @GetMapping("/ejecutar/{parametro}/{filtro1}/{filtro2}")
    public String ejecutar(@PathVariable("parametro") String parametro, @PathVariable("filtro1") String filtro1, @PathVariable("filtro2") String filtro2, Model model) {
        //Debemos de rellenar productos y categorías para que no de error la página
        model.addAttribute("productos", productoService.listarProductos());
        model.addAttribute("categorias", categoriaService.listarCategorias());
        //Almcenaremos en la variable "resultado" el resultado de la consulta y lo mostraremos en el HTML
        //Ejercicio 1
        if (parametro.equals("buscarProductosPrecioMenorQue")) {
            model.addAttribute("resultado", productoService.buscarProductosPrecioMenorQue(Double.parseDouble(filtro1)));
            //Ejercicio 2
        } else if (parametro.equals("buscarProductosPrecioMayorQue")) {
            model.addAttribute("resultado", productoService.buscarProductosPrecioMayorQue(Double.parseDouble(filtro1)));
            //Ejercicio 3
        } else if (parametro.equals("buscarProducto")) {
            model.addAttribute("resultado", productoService.buscarProducto(filtro1));
            //jercicio 4
        } else if (parametro.equals("buscarProductosContienePortatil")){
            model.addAttribute("resultado", productoService.buscarProductosContienePortatil(filtro1));
            //Ejercicio 5
        } else if (parametro.equals("buscarProductosEmpiezaDisco")) {
            model.addAttribute("resultado", productoService.buscarProductosEmpiezaDisco(filtro1));
            //Ejercicio 6
        } else if (parametro.equals("buscarProductoAcabaGB")) {
            model.addAttribute("resultado", productoService.buscarProductoAcabaGB(filtro1));
            //Ejercicio 7
        } else if(parametro.equals("buscarProductosComponentes")){
            model.addAttribute("resultado", productoService.buscarProductosComponentes(filtro1));
            //Ejercicio 8
        } else if(parametro.equals("buscarPerifericosMenor100")) {
            model.addAttribute("resultado", productoService.buscarPerifericoMenor100(filtro1, filtro2));
            //Ejercicio 9
        } else if (parametro.equals("buscarAlmacenamientoDisco")) {
            model.addAttribute("resultado", productoService.buscarAlmacenamientoDisco(filtro1, filtro2));
            //Ejercicio 10
        } else if (parametro.equals("buscarRedesMenor100")) {
            model.addAttribute("resultado", productoService.buscarRedesMenor100(filtro1, filtro2));
            //Ejercicio 11
        } else if (parametro.equals("buscarSSD0PrecioMenor30")) {
            model.addAttribute("resultado", productoService.buscarSSD0PrecioMenor30(filtro1, filtro2));
            //Ejercicio 12
        } else if (parametro.equals("productosOrdenadosPrecioAsc")) {
            model.addAttribute("resultado", productoService.productosOrdenadosPrecioAsc(filtro1, filtro2));
            //Ejercicio 13
        } else if (parametro.equals("portatilesOrdenadosPrecioDesc")) {
            model.addAttribute("resultado", productoService.portatilesOrdenadosPrecioDesc(filtro1, filtro2));
            //Ejercicio 14
        } else if (parametro.equals("productosEntre50y200")) {
            model.addAttribute("resultado", productoService.productosEntre50y200(filtro1, filtro2));
            //Ejercicio 15
        } else {
            model.addAttribute("resultado", productoService.componentesMayor100(filtro1, filtro2));
        }
        return "productos";
    }
}
=======
        model.addAttribute("productos", service.listarProductos());
        return "productos";
    }

    @PostMapping
    public String guardar(Producto producto) {
        service.guardarProducto(producto);
        return "redirect:/productos";
    }
}
>>>>>>> e7411784e5c7b9b2344dbd9e965ebf3f3e07b3b3
