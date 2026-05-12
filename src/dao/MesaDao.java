package com.foodcore.dao;

import com.foodcore.model.sede.Mesa;
import com.foodcore.util.ConexionDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class MesaDao implements IGenericDao<Mesa> {
    private final Connection conexion;
    public MesaDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(Mesa m) { /* TODO */ }
    @Override public void actualizar(Mesa m) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public Mesa buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<Mesa> listarTodos() { /* TODO */ return new ArrayList<>(); }
    public List<Mesa> listarPorSede(int sedeId) { /* TODO */ return new ArrayList<>(); }
}
