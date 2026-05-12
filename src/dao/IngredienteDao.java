package com.foodcore.dao;

import com.foodcore.model.inventario.Ingrediente;
import com.foodcore.util.ConexionDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class IngredienteDao implements IGenericDao<Ingrediente> {
    private final Connection conexion;
    public IngredienteDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(Ingrediente i) { /* TODO */ }
    @Override public void actualizar(Ingrediente i) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public Ingrediente buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<Ingrediente> listarTodos() { /* TODO */ return new ArrayList<>(); }
    public List<Ingrediente> listarPorSede(int sedeId) { /* TODO */ return new ArrayList<>(); }
    public List<Ingrediente> listarBajoStockPorSede(int sedeId) { /* TODO */ return new ArrayList<>(); }
}
