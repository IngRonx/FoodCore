package com.foodcore.dao;

import com.foodcore.model.menu.Producto;
import com.foodcore.util.ConexionDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class ProductoDao implements IGenericDao<Producto> {
    private final Connection conexion;
    public ProductoDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(Producto p) { /* TODO */ }
    @Override public void actualizar(Producto p) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public Producto buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<Producto> listarTodos() { /* TODO */ return new ArrayList<>(); }
    public List<Producto> listarDisponibles() { /* TODO */ return new ArrayList<>(); }
}
