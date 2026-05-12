package com.foodcore.dao;

import com.foodcore.model.sede.Sede;
import com.foodcore.util.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SedeDao implements IGenericDao<Sede> {
    private final Connection conexion;
    public SedeDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(Sede s) { /* TODO */ }
    @Override public void actualizar(Sede s) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public Sede buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<Sede> listarTodos() { /* TODO */ return new ArrayList<>(); }
}
