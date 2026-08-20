package com.investigacion.repository;

import com.investigacion.modelo.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepository {

    private final List<Producto> productos = new ArrayList<>();

    public void guardar(Producto producto) {
        productos.add(producto);
    }

    public Producto buscarPorId(int id) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }

        return null;
    }

    public List<Producto> listarTodos() {
        return productos;
    }

    public boolean actualizar(Producto productoActualizado) {
        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == productoActualizado.getId()) {
                productos.set(i, productoActualizado);
                return true;
            }
        }

        return false;
    }

    public boolean eliminarPorId(int id) {
        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == id) {
                productos.remove(i);
                return true;
            }
        }

        return false;
    }
}