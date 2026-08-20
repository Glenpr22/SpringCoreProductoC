package com.investigacion.repository;

import com.investigacion.modelo.Categoria;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoriaRepository {

    private final List<Categoria> categorias = new ArrayList<>();

    public void guardar(Categoria categoria) {
        categorias.add(categoria);
    }

    public Categoria buscarPorId(int id) {
        for (Categoria categoria : categorias) {
            if (categoria.getId() == id) {
                return categoria;
            }
        }

        return null;
    }

    public List<Categoria> listarTodas() {
        return categorias;
    }

    public boolean actualizar(Categoria categoriaActualizada) {
        for (int i = 0; i < categorias.size(); i++) {

            if (categorias.get(i).getId() == categoriaActualizada.getId()) {
                categorias.set(i, categoriaActualizada);
                return true;
            }
        }

        return false;
    }

    public boolean eliminarPorId(int id) {
        for (int i = 0; i < categorias.size(); i++) {

            if (categorias.get(i).getId() == id) {
                categorias.remove(i);
                return true;
            }
        }

        return false;
    }
}