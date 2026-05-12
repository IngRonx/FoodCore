package com.foodcore.dao;

import java.util.List;

public interface IGenericDao<T> {
    void guardar(T objeto);
    void actualizar(T objeto);
    void eliminar(int id);
    T buscarPorId(int id);
    List<T> listarTodos();
}
