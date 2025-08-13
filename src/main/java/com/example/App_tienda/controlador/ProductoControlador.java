package com.example.App_tienda.controlador;

import com.example.App_tienda.entidad.Producto;
import com.example.App_tienda.servicio.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("productos")
@CrossOrigin(origins = "http://localhost:4200")

public class ProductoControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @GetMapping
    public List<Producto> leer() {
        List<Producto> productos = productoServicio.mostrarProductos();
        return productos;
    }

//Buscar producto por id
    @GetMapping("/{id}")
    public Optional<Producto> buscarProductoPorId(@PathVariable Long id) {
    return productoServicio.buscarProductoPorId(id);
    }

    //Guardar producto
    @PostMapping("/guardar")
    public Producto guardarProducto(@RequestBody Producto producto) {
        return productoServicio.guardarProducto(producto);
    }

    @PutMapping("/actualizar/{id}")
    public Optional<Producto> actualizarProducto(@PathVariable long id,
                                                 @RequestBody Producto producto){
        Producto productoActualizado = productoServicio.actualizarProducto(id, producto);
        if (productoActualizado != null) {
            return Optional.of(productoActualizado);
        } else {
            return Optional.empty();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        boolean eliminado = productoServicio.eliminarProducto(id);
        if (eliminado) {
            return "Producto eliminado correctamente";
        } else {
            return "No se pudo eliminar el producto";
        }
    }
}
