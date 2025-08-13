package com.example.App_tienda.servicio;

import com.example.App_tienda.entidad.Producto;
import com.example.App_tienda.repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {
    @Autowired
    private ProductoRepositorio productoRepositorio;

    public List<Producto> mostrarProductos() {
        return productoRepositorio.findAll();
    }

    public Optional<Producto> buscarProductoPorId(Long id) {
        return productoRepositorio.findById(id);
    }

    public Producto guardarProducto(Producto producto) {
        productoRepositorio.save(producto);
        return producto;
    }

    public boolean eliminarProducto(Long id) {
        productoRepositorio.deleteById(id);
        return false;
    }

    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Optional<Producto> optionalProducto = productoRepositorio.findById(id);
        if (optionalProducto.isPresent()) {
            Producto productoExiatente = optionalProducto.get();
            productoExiatente.setNombre((productoActualizado.getNombre()));
            productoExiatente.setPrecio((productoActualizado.getPrecio()));
            productoExiatente.setStock((productoActualizado.getStock()));
            return  productoRepositorio.save(productoExiatente);
        }else {
            return null;
        }

}
}
