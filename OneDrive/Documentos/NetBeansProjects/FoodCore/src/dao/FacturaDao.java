package com.foodcore.dao;

import com.foodcore.model.facturacion.Factura;
import com.foodcore.util.ConexionDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class FacturaDao implements IGenericDao<Factura> {
    private final Connection conexion;
    public FacturaDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(Factura f) { /* TODO */ }
    @Override public void actualizar(Factura f) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public Factura buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<Factura> listarTodos() { /* TODO */ return new ArrayList<>(); }
    public List<Factura> listarPorSede(int sedeId) { /* TODO */ return new ArrayList<>(); }
    public List<Factura> listarPorCierreCaja(int cierreId) { /* TODO */ return new ArrayList<>(); }
}
