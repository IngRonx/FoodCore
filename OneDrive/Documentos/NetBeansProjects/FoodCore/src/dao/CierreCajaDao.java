package com.foodcore.dao;

import com.foodcore.model.facturacion.CierreCaja;
import com.foodcore.util.ConexionDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class CierreCajaDao implements IGenericDao<CierreCaja> {
    private final Connection conexion;
    public CierreCajaDao() { this.conexion = ConexionDB.getInstancia().getConexion(); }

    @Override public void guardar(CierreCaja c) { /* TODO */ }
    @Override public void actualizar(CierreCaja c) { /* TODO */ }
    @Override public void eliminar(int id) { /* TODO */ }
    @Override public CierreCaja buscarPorId(int id) { /* TODO */ return null; }
    @Override public List<CierreCaja> listarTodos() { /* TODO */ return new ArrayList<>(); }
    public List<CierreCaja> listarPorSede(int sedeId) { /* TODO */ return new ArrayList<>(); }
}
